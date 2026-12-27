package com.mahashakti.mahashaktiBE.service;

import com.mahashakti.mahashaktiBE.constants.EggType;
import com.mahashakti.mahashaktiBE.entities.EggSaleEntity;
import com.mahashakti.mahashaktiBE.entities.PaymentsEntity;
import com.mahashakti.mahashaktiBE.exception.MismatchException;
import com.mahashakti.mahashaktiBE.exception.ResourceNotFoundException;
import com.mahashakti.mahashaktiBE.repository.EggSaleRepository;
import com.mahashakti.mahashaktiBE.repository.PaymentsRepository;
import com.mahashakti.mahashaktiBe.model.EggSale;
import com.mahashakti.mahashaktiBe.model.EggSaleCredit;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.ArrayList;
import java.util.HashMap;


@Service
@RequiredArgsConstructor
@Slf4j
public class EggSaleService {

    private final EggSaleRepository eggSaleRepository;
    private final DataService dataService;
    private final AnalyticsService analyticsService;
    private final PaymentsRepository paymentsRepository;

    public List<EggSaleEntity> getAllEggSales(Date startDate, Date endDate, Integer vendorId, Boolean paid,
                                              Integer eggTypeId) {

        if(Objects.isNull(vendorId) && Objects.isNull(paid)) {
            if(Objects.isNull(eggTypeId))
                return eggSaleRepository.findBySaleDateBetweenOrderBySaleDateAsc(startDate, endDate);
            else
                return eggSaleRepository.findBySaleDateBetweenAndEggTypeIdOrderBySaleDateAsc(startDate, endDate, eggTypeId);
        }
        if(!Objects.isNull(vendorId) && !Objects.isNull(paid))
            return eggSaleRepository.findBySaleDateBetweenAndVendorIdAndPaidAndEggTypeIdOrderBySaleDateAsc(startDate, endDate, vendorId, paid, eggTypeId);

        if(Objects.isNull(vendorId)) return eggSaleRepository.findBySaleDateBetweenAndPaidAndEggTypeIdOrderBySaleDateAsc(startDate, endDate, paid, eggTypeId);
        return eggSaleRepository.findBySaleDateBetweenAndVendorIdAndEggTypeIdOrderBySaleDateAsc(startDate, endDate, vendorId, eggTypeId);

    }

    @Transactional
    public EggSaleEntity postEggSale(EggSale eggSale) {

        EggSaleEntity eggSaleEntity = new EggSaleEntity();
        BeanUtils.copyProperties(eggSale, eggSaleEntity);
        eggSaleEntity.setVendor(dataService.getVendorById(eggSale.getVendorId()));
        eggSaleEntity.setEggType(dataService.getEggTypeById(eggSale.getEggTypeId()));
        eggSaleEntity.setPaid(eggSale.getAmount().compareTo(eggSale.getPaidAmount()) > 0 ? Boolean.FALSE : Boolean.TRUE);

        eggSaleEntity = eggSaleRepository.save(eggSaleEntity);
        analyticsService.decrementEggStockCount(eggSaleEntity.getSoldCount(), EggType.valueOf(eggSaleEntity.getEggType().getName()));

        if(eggSaleEntity.getPaidAmount().compareTo(BigDecimal.ZERO) > 0) {
            createRelatedPayment(eggSaleEntity);
        }

        return eggSaleEntity;
    }

    public EggSaleEntity getEggSaleById(UUID saleId) {
        Optional<EggSaleEntity> saleEntityOptional = eggSaleRepository.findById(saleId);
        if(saleEntityOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Sale Resource Not Found %s", saleId));

        return saleEntityOptional.get();
    }

    public List<EggSaleEntity> getEggSaleLatest() {
        Optional<EggSaleEntity> eggSaleEntityOptionalLatest = eggSaleRepository.findTopByOrderBySaleDateDesc();
        if(eggSaleEntityOptionalLatest.isEmpty())
            throw new ResourceNotFoundException("Latest Sale Resource Not Found %s");

        return getAllEggSales(eggSaleEntityOptionalLatest.get().getSaleDate(), eggSaleEntityOptionalLatest.get().getSaleDate(), null, null, null);
    }


    @Transactional
    public EggSaleEntity putEggSaleById(UUID eggSaleId, EggSale eggSale) {

        if(!eggSaleId.equals(eggSale.getId()))
            throw new MismatchException("Sale Resource ID Mismatch in Put Request");

        EggSaleEntity eggSaleEntityInDb = getEggSaleById(eggSaleId);

        String originalPaymentRemarks = eggSaleEntityInDb.getPaymentRemarks();
        BigDecimal originalPaidAmount = eggSaleEntityInDb.getPaidAmount();
        Integer originalVendorId = eggSaleEntityInDb.getVendor().getId();

        Integer soldCountBefore = eggSaleEntityInDb.getSoldCount();

        BeanUtils.copyProperties(eggSale, eggSaleEntityInDb, "createdBy", "createdAt");
        eggSaleEntityInDb.setEggType(dataService.getEggTypeById(eggSale.getEggTypeId()));
        eggSaleEntityInDb.setPaid(eggSale.getAmount().compareTo(eggSale.getPaidAmount()) > 0 ? Boolean.FALSE : Boolean.TRUE);

        if(!eggSale.getVendorId().equals(originalVendorId))
            eggSaleEntityInDb.setVendor(dataService.getVendorById(eggSale.getVendorId()));

        EggSaleEntity eggSaleEntitySaved = eggSaleRepository.save(eggSaleEntityInDb);

        if(!eggSaleEntitySaved.getSoldCount().equals(soldCountBefore)) {
            analyticsService.incrementEggStockCount(soldCountBefore, EggType.valueOf((eggSaleEntitySaved.getEggType().getName())));
            analyticsService.decrementEggStockCount(eggSaleEntitySaved.getSoldCount(), EggType.valueOf(eggSaleEntitySaved.getEggType().getName()));
        }

        // Update payments too, if related data is changed
        if(!eggSale.getPaidAmount().equals(originalPaidAmount)
                || !eggSale.getPaymentRemarks().equals(originalPaymentRemarks)
                || !eggSale.getVendorId().equals(originalVendorId)) {
            updateRelatedPayment(eggSaleEntitySaved);
        }

        return eggSaleEntitySaved;
    }

    @Transactional
    public void deleteEggSaleById(UUID saleId) {

        EggSaleEntity eggSaleEntity = getEggSaleById(saleId);

        if(eggSaleEntity.getPaidAmount().compareTo(BigDecimal.ZERO) > 0) {
            Optional<PaymentsEntity> paymentsEntityInDbOptional = paymentsRepository.findByEggSaleId(saleId);
            if(paymentsEntityInDbOptional.isPresent()) {
                paymentsRepository.deleteByEggSaleId(saleId);
            }
        }

        eggSaleRepository.deleteById(saleId);
        analyticsService.incrementEggStockCount(eggSaleEntity.getSoldCount(), EggType.valueOf(eggSaleEntity.getEggType().getName()));

    }

    public List<EggSaleCredit> getCredits() {

        List<EggSaleEntity> allCreditSales = eggSaleRepository.findByPaid(Boolean.FALSE);
        if(allCreditSales.isEmpty()) return new ArrayList<>();

        HashMap<Integer, EggSaleCredit> creditAmountsByVendor = new HashMap<>();

        for (EggSaleEntity eggSaleEntity : allCreditSales) {
            Integer vendorId = eggSaleEntity.getVendor().getId();
            String vendorName = eggSaleEntity.getVendor().getName();
            BigDecimal amount = eggSaleEntity.getAmount().subtract(eggSaleEntity.getPaidAmount());

            creditAmountsByVendor.merge(
                    vendorId,
                    new EggSaleCredit(amount, vendorId, vendorName),
                    (existing, toMerge) -> new EggSaleCredit(existing.getAmount().add(toMerge.getAmount()), vendorId, vendorName )
            );
        }
        return new ArrayList<>(creditAmountsByVendor.values());
    }

    private void updateRelatedPayment(EggSaleEntity eggSaleEntity) {

        Optional<PaymentsEntity> paymentsEntityInDbOptional = paymentsRepository.findByEggSaleId(eggSaleEntity.getId());

        if(paymentsEntityInDbOptional.isPresent()) {

            PaymentsEntity paymentsEntityInDb = paymentsEntityInDbOptional.get();

            paymentsEntityInDb.setVendor(eggSaleEntity.getVendor());
            paymentsEntityInDb.setRemarks(eggSaleEntity.getPaymentRemarks());
            paymentsEntityInDb.setAmount(eggSaleEntity.getPaidAmount());
            paymentsEntityInDb.setUpdatedBy(eggSaleEntity.getUpdatedBy());

            paymentsRepository.save(paymentsEntityInDb);
        } else {

            PaymentsEntity paymentsEntity = new PaymentsEntity();

            BeanUtils.copyProperties(eggSaleEntity, paymentsEntity, "updatedBy");

            paymentsEntity.setEggSale(eggSaleEntity);
            paymentsEntity.setPaymentDate(new Date());
            paymentsEntity.setRemarks(eggSaleEntity.getPaymentRemarks());
            paymentsEntity.setAmount(eggSaleEntity.getPaidAmount());
            paymentsEntity.setCreatedBy(eggSaleEntity.getUpdatedBy());

            paymentsRepository.save(paymentsEntity);
        }
    }

    private void createRelatedPayment(EggSaleEntity eggSaleEntity) {

        PaymentsEntity paymentsEntity = new PaymentsEntity();

        BeanUtils.copyProperties(eggSaleEntity, paymentsEntity);

        paymentsEntity.setEggSale(eggSaleEntity);
        paymentsEntity.setPaymentDate(eggSaleEntity.getSaleDate());
        paymentsEntity.setRemarks(eggSaleEntity.getPaymentRemarks());
        paymentsEntity.setAmount(eggSaleEntity.getPaidAmount());
        paymentsEntity.setCreatedBy(eggSaleEntity.getCreatedBy());

        paymentsRepository.save(paymentsEntity);
    }

}

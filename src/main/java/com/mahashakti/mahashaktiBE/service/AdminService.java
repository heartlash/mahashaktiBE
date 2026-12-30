package com.mahashakti.mahashaktiBE.service;

import com.mahashakti.mahashaktiBE.entities.MaterialEntity;
import com.mahashakti.mahashaktiBE.entities.OperationalExpenseItemEntity;
import com.mahashakti.mahashaktiBE.entities.UnitEntity;
import com.mahashakti.mahashaktiBE.entities.ShedEntity;
import com.mahashakti.mahashaktiBE.entities.EggTypeEntity;
import com.mahashakti.mahashaktiBE.entities.AdditionalRevenueTypeEntity;
import com.mahashakti.mahashaktiBE.entities.PartnerEntity;
import com.mahashakti.mahashaktiBE.entities.EggStockChangeCategoryEntity;
import com.mahashakti.mahashaktiBE.entities.PaymentModeEntity;
import com.mahashakti.mahashaktiBE.entities.LenderTypeEntity;
import com.mahashakti.mahashaktiBE.entities.LenderEntity;
import com.mahashakti.mahashaktiBE.exception.InvalidDataStateException;
import com.mahashakti.mahashaktiBE.exception.MismatchException;
import com.mahashakti.mahashaktiBE.exception.ResourceNotFoundException;
import com.mahashakti.mahashaktiBE.repository.MaterialRepository;
import com.mahashakti.mahashaktiBE.repository.OperationalExpenseItemRepository;
import com.mahashakti.mahashaktiBE.repository.ShedsRepository;
import com.mahashakti.mahashaktiBE.repository.UnitRepository;
import com.mahashakti.mahashaktiBE.repository.EggTypeRepository;
import com.mahashakti.mahashaktiBE.repository.AdditionalRevenueTypeRepository;
import com.mahashakti.mahashaktiBE.repository.PartnerRepository;
import com.mahashakti.mahashaktiBE.repository.PartnersPayoutRepository;
import com.mahashakti.mahashaktiBE.repository.EggStockChangeCategoryRepository;
import com.mahashakti.mahashaktiBE.repository.PaymentModeRepository;
import com.mahashakti.mahashaktiBE.repository.EggStockRepository;
import com.mahashakti.mahashaktiBE.repository.LenderTypeRepository;
import com.mahashakti.mahashaktiBE.repository.LenderRepository;
import com.mahashakti.mahashaktiBe.model.Material;
import com.mahashakti.mahashaktiBe.model.OperationalExpenseItem;
import com.mahashakti.mahashaktiBe.model.Unit;
import com.mahashakti.mahashaktiBe.model.Shed;
import com.mahashakti.mahashaktiBe.model.EggType;
import com.mahashakti.mahashaktiBe.model.AdditionalRevenueType;
import com.mahashakti.mahashaktiBe.model.Partner;
import com.mahashakti.mahashaktiBe.model.EggStockChangeCategory;
import com.mahashakti.mahashaktiBe.model.PaymentMode;
import com.mahashakti.mahashaktiBe.model.LenderType;
import com.mahashakti.mahashaktiBe.model.Lender;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AdminService {

    private final UnitRepository unitRepository;
    private final MaterialRepository materialRepository;
    private final OperationalExpenseItemRepository operationalExpenseItemRepository;
    private final ShedsRepository shedsRepository;
    private final FlockService flockService;
    private final EggTypeRepository eggTypeRepository;
    private final AdditionalRevenueTypeRepository additionalRevenueTypeRepository;
    private final PartnerRepository partnerRepository;
    private final PartnersPayoutRepository partnersPayoutRepository;
    private final EggStockChangeCategoryRepository eggStockChangeCategoryRepository;
    private final PaymentModeRepository paymentModeRepository;
    private final EggStockRepository eggStockRepository;
    private final LenderTypeRepository lenderTypeRepository;
    private final LenderRepository lenderRepository;
    private final DataService dataService;


    public UnitEntity addUnit(Unit unit) {
        UnitEntity unitEntity = new UnitEntity();
        BeanUtils.copyProperties(unit, unitEntity);
        return unitRepository.save(unitEntity);

    }

    public UnitEntity updateUnit(Integer unitId, Unit unit) {

        if(!unitId.equals(unit.getId())) throw new MismatchException("Unit ID Mismatch in Put Request");

        Optional<UnitEntity> unitsOptional = unitRepository.findById(unitId);
        if(unitsOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Unit Resource Not Found: %d", unitId));
        UnitEntity unitEntity = new UnitEntity();

        BeanUtils.copyProperties(unit, unitEntity);
        return unitRepository.save(unitEntity);

    }

    public void deleteUnit(Integer unitId) {
        Optional<UnitEntity> unitsOptional = unitRepository.findById(unitId);
        if(unitsOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Unit Resource Not Found: %d", unitId));
        unitRepository.deleteById(unitId);

    }

    public MaterialEntity addMaterial(Material material) {
        MaterialEntity materialEntity = new MaterialEntity();
        BeanUtils.copyProperties(material, materialEntity, "unit");

        Optional<UnitEntity> unitsOptional = unitRepository.findById(material.getUnitId());
        if(unitsOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Unit Resource Not Found: %d", material.getUnitId()));
        materialEntity.setUnit(unitsOptional.get());

        return materialRepository.save(materialEntity);

    }

    public MaterialEntity updateMaterial(Integer materialId, Material material) {

        if(!materialId.equals(material.getId())) throw new MismatchException("Material ID Mismatch in Put Request");

        Optional<MaterialEntity> materialEntityOptional = materialRepository.findById(materialId);
        if(materialEntityOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Material Resource Not Found: %d", materialId));

        Optional<UnitEntity> unitsOptional = unitRepository.findById(material.getUnitId());
        if(unitsOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Unit Resource Not Found: %d", material.getUnitId()));

        MaterialEntity materialEntity = new MaterialEntity();
        BeanUtils.copyProperties(material, materialEntity);
        materialEntity.setUnit(unitsOptional.get());

        return materialRepository.save(materialEntity);

    }

    public void deleteMaterial(Integer materialId) {
        Optional<MaterialEntity> materialEntityOptional = materialRepository.findById(materialId);
        if(materialEntityOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Unit Resource Not Found: %d", materialId));
        materialRepository.deleteById(materialId);
    }

    public OperationalExpenseItemEntity addOperationalExpenseItem(OperationalExpenseItem operationalExpenseItem) {
        OperationalExpenseItemEntity operationalExpenseItemEntity = new OperationalExpenseItemEntity();
        BeanUtils.copyProperties(operationalExpenseItem, operationalExpenseItemEntity);
        return operationalExpenseItemRepository.save(operationalExpenseItemEntity);

    }

    public OperationalExpenseItemEntity updateOperationalExpenseItem(Integer operationalExpenseItemId, OperationalExpenseItem operationalExpenseItem) {

        if(!operationalExpenseItemId.equals(operationalExpenseItem.getId()))
            throw new MismatchException("Operational Expense Item ID Mismatch in Put Request");

        Optional<OperationalExpenseItemEntity> operationalExpenseItemEntityOptional = operationalExpenseItemRepository
                .findById(operationalExpenseItemId);

        if(operationalExpenseItemEntityOptional.isEmpty())
            throw new ResourceNotFoundException(
                    String.format("Operational Expense Item Resource Not Found: %d", operationalExpenseItemId));

        OperationalExpenseItemEntity operationalExpenseItemEntity = new OperationalExpenseItemEntity();

        BeanUtils.copyProperties(operationalExpenseItem, operationalExpenseItemEntity);
        return operationalExpenseItemRepository.save(operationalExpenseItemEntity);

    }

    public void deleteOperationalExpenseItem(Integer operationalExpenseItemId) {
        Optional<OperationalExpenseItemEntity> operationalExpenseItemEntityOptional = operationalExpenseItemRepository
                .findById(operationalExpenseItemId);

        if(operationalExpenseItemEntityOptional.isEmpty())
            throw new ResourceNotFoundException(
                    String.format("Operational Expense Item Resource Not Found: %d", operationalExpenseItemId));

        operationalExpenseItemRepository.deleteById(operationalExpenseItemId);

    }

    public ShedEntity addShed(Shed shed) {
        ShedEntity shedEntity = new ShedEntity();
        BeanUtils.copyProperties(shed, shedEntity);
        return shedsRepository.save(shedEntity);
    }

    public ShedEntity updateShed(Integer shedId, Shed shed) {

        if(!shedId.equals(shed.getId())) throw new MismatchException("Shed ID Mismatch in Put Request");

        Optional<ShedEntity> shedOptional = shedsRepository.findById(shedId);
        if(shedOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Shed Resource Not Found: %d", shedId));

        ShedEntity shedEntity = new ShedEntity();
        BeanUtils.copyProperties(shed, shedEntity);
        return shedsRepository.save(shedEntity);
    }

    public void deleteShed(Integer shedId) {
        if(flockService.getFlockShedCount(shedId).getCount() == 0) {
            Optional<ShedEntity> shedOptional = shedsRepository.findById(shedId);
            if (shedOptional.isEmpty())
                throw new ResourceNotFoundException(String.format("Shed Resource Not Found: %d", shedId));
            shedsRepository.deleteById(shedId);
        } else {
            throw new InvalidDataStateException(String.format("Flock count not zero for :%d", shedId));
        }

    }

    public EggTypeEntity addEggType(EggType eggType) {
        EggTypeEntity eggTypeEntity = new EggTypeEntity();
        BeanUtils.copyProperties(eggType, eggTypeEntity);
        return eggTypeRepository.save(eggTypeEntity);
    }

    public EggTypeEntity updateEggType(Integer eggTypeId, EggType eggType) {

        if(!eggTypeId.equals(eggType.getId())) throw new MismatchException("Egg Type ID Mismatch in Put Request");

        Optional<EggTypeEntity> eggTypeEntityOptional = eggTypeRepository.findById(eggTypeId);
        if(eggTypeEntityOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Egg Type Resource Not Found: %d", eggTypeId));

        EggTypeEntity eggTypeEntity = new EggTypeEntity();
        BeanUtils.copyProperties(eggType, eggTypeEntity);
        return eggTypeRepository.save(eggTypeEntity);
    }

    public void deleteEggType(Integer eggTypeId) {
        // not sure if ever going to delete egg type
        /*
        EggTypeEntity eggTypeEntity = dataService.getEggTypeById(eggTypeId);
        if(eggTypeEntity.getName().equals("GRADE_A"))
            if(analyticsService.getAnalyticsEggStock().getGRADEA() == 0) {
            Optional<EggTypekEntity> shedOptional = shedsRepository.findById(shedId);
            if (shedOptional.isEmpty())
                throw new ResourceNotFoundException(String.format("Shed Resource Not Found: %d", shedId));
            shedsRepository.deleteById(shedId);
        } else {
            throw new InvalidDataStateException(String.format("Flock count not zero for :%d", shedId));
        }

         */
    }

    public AdditionalRevenueTypeEntity addAdditionalRevenueType(AdditionalRevenueType additionalRevenueType) {
        AdditionalRevenueTypeEntity additionalRevenueTypeEntity = new AdditionalRevenueTypeEntity();
        BeanUtils.copyProperties(additionalRevenueType, additionalRevenueTypeEntity);

        Optional<UnitEntity> unitsOptional = unitRepository.findById(additionalRevenueType.getUnitId());
        if(unitsOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Unit Resource Not Found: %d", additionalRevenueType.getUnitId()));
        additionalRevenueTypeEntity.setUnit(unitsOptional.get());

        return additionalRevenueTypeRepository.save(additionalRevenueTypeEntity);
    }

    public AdditionalRevenueTypeEntity updateAdditionalRevenueType(Integer additionalRevenueTypeId, AdditionalRevenueType additionalRevenueType) {
        if (!additionalRevenueTypeId.equals(additionalRevenueType.getId()))
            throw new MismatchException("Additional Revenue Type ID Mismatch in Put Request");

        AdditionalRevenueTypeEntity additionalRevenueTypeEntityInDb = dataService.getAdditionalRevenueTypeById(additionalRevenueTypeId);

        Optional<AdditionalRevenueTypeEntity> byName = additionalRevenueTypeRepository.findById(additionalRevenueType.getId());
        if (byName.isPresent() && !byName.get().getId().equals(additionalRevenueTypeId))
            throw new InvalidDataStateException(
                    String.format("Additional Revenue Type name already exists: %s", additionalRevenueType.getName()));

        BeanUtils.copyProperties(additionalRevenueType, additionalRevenueTypeEntityInDb);
        return additionalRevenueTypeRepository.save(additionalRevenueTypeEntityInDb);
    }

    public void deleteAdditionalRevenueType(Integer additionalRevenueTypeId) {
        Optional<AdditionalRevenueTypeEntity> additionalRevenueTypeEntityOptional = additionalRevenueTypeRepository.findById(additionalRevenueTypeId);

        if(additionalRevenueTypeEntityOptional.isEmpty())
            throw new ResourceNotFoundException(
                    String.format("Additional Revenue Type Resource Not Found: %d", additionalRevenueTypeId));

        additionalRevenueTypeRepository.deleteById(additionalRevenueTypeId);

    }

    public PartnerEntity addPartner(Partner partner) {
        PartnerEntity partnerEntity = new PartnerEntity();
        BeanUtils.copyProperties(partner, partnerEntity);
        return partnerRepository.save(partnerEntity);
    }

    public PartnerEntity updatePartner(Integer partnerId, Partner partner) {
        if (!partnerId.equals(partner.getId()))
            throw new MismatchException("Partner ID Mismatch in Put Request");

        Optional<PartnerEntity> partnerEntityOptional = partnerRepository.findById(partnerId);
        if (partnerEntityOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Partner Resource Not Found: %d", partnerId));

        PartnerEntity partnerEntity = new PartnerEntity();
        BeanUtils.copyProperties(partner, partnerEntity);
        return partnerRepository.save(partnerEntity);
    }

    public void deletePartner(Integer partnerId) {
        Optional<PartnerEntity> partnerEntityOptional = partnerRepository.findById(partnerId);
        if (partnerEntityOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Partner Resource Not Found: %d", partnerId));

        partnerRepository.deleteById(partnerId);
    }

    public EggStockChangeCategoryEntity addEggStockChangeCategory(EggStockChangeCategory eggStockChangeCategory) {
        EggStockChangeCategoryEntity eggStockChangeCategoryEntity = new EggStockChangeCategoryEntity();
        BeanUtils.copyProperties(eggStockChangeCategory, eggStockChangeCategoryEntity);
        return eggStockChangeCategoryRepository.save(eggStockChangeCategoryEntity);
    }

    public EggStockChangeCategoryEntity updateEggStockChangeCategory(Integer eggStockChangeCategoryId,
                                                                     EggStockChangeCategory eggStockChangeCategory) {
        if (!eggStockChangeCategoryId.equals(eggStockChangeCategory.getId()))
            throw new MismatchException("Egg Stock Change Category ID Mismatch in Put Request");

        EggStockChangeCategoryEntity eggStockChangeCategoryEntityInDb
                = dataService.getEggStockChangeCategoryById(eggStockChangeCategoryId);

        BeanUtils.copyProperties(eggStockChangeCategory, eggStockChangeCategoryEntityInDb);
        return eggStockChangeCategoryRepository.save(eggStockChangeCategoryEntityInDb);
    }

    public void deleteEggStockChangeCategory(Integer eggStockChangeCategoryId) {
        Optional<EggStockChangeCategoryEntity> eggStockChangeCategoryEntityOptional = eggStockChangeCategoryRepository
                .findById(eggStockChangeCategoryId);

        if (eggStockChangeCategoryEntityOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Egg Stock Change Resource Not Found: %d", eggStockChangeCategoryId));

        eggStockChangeCategoryRepository.deleteById(eggStockChangeCategoryId);
    }

    public PaymentModeEntity addPaymentMode(PaymentMode paymentMode) {
        PaymentModeEntity paymentModeEntity = new PaymentModeEntity();
        BeanUtils.copyProperties(paymentMode, paymentModeEntity);
        return paymentModeRepository.save(paymentModeEntity);
    }

    public PaymentModeEntity updatePaymentMode(Integer paymentModeId, PaymentMode paymentMode) {
        if (!paymentModeId.equals(paymentMode.getId()))
            throw new MismatchException("Payment Mode ID Mismatch in Put Request");

        PaymentModeEntity paymentModeEntityInDb = dataService.getPaymentModeById(paymentModeId);

        BeanUtils.copyProperties(paymentMode, paymentModeEntityInDb);
        return paymentModeRepository.save(paymentModeEntityInDb);
    }

    public void deletePaymentMode(Integer paymentModeId) {
        Optional<PaymentModeEntity> paymentModeEntityOptional = paymentModeRepository.findById(paymentModeId);

        if (paymentModeEntityOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Payment Mode Resource Not Found: %d", paymentModeId));

        paymentModeRepository.deleteById(paymentModeId);
    }

    public LenderTypeEntity addLenderType(LenderType lenderType) {
        LenderTypeEntity lenderTypeEntity = new LenderTypeEntity();
        BeanUtils.copyProperties(lenderType, lenderTypeEntity);
        return lenderTypeRepository.save(lenderTypeEntity);
    }

    public LenderTypeEntity updateLenderType(Integer lenderTypeId, LenderType lenderType) {
        if (!lenderTypeId.equals(lenderType.getId()))
            throw new MismatchException("Lender Type ID Mismatch in Put Request");

        LenderTypeEntity lenderTypeEntityInDb = dataService.getLenderTypeById(lenderTypeId);

        BeanUtils.copyProperties(lenderType, lenderTypeEntityInDb);
        return lenderTypeRepository.save(lenderTypeEntityInDb);
    }

    public void deleteLenderType(Integer lenderTypeId) {
        dataService.getLenderTypeById(lenderTypeId);
        lenderTypeRepository.deleteById(lenderTypeId);
    }

    public LenderEntity addLender(Lender lender) {
        LenderEntity lenderEntity = new LenderEntity();
        BeanUtils.copyProperties(lender, lenderEntity, "lenderType");
        lenderEntity.setLenderType(dataService.getLenderTypeById(lender.getLenderTypeId()));
        return lenderRepository.save(lenderEntity);
    }

    public LenderEntity updateLender(Integer lenderId, Lender lender) {
        if (!lenderId.equals(lender.getId()))
            throw new MismatchException("Lender ID Mismatch in Put Request");

        LenderEntity lenderEntityInDb = dataService.getLenderById(lenderId);

        BeanUtils.copyProperties(lender, lenderEntityInDb, "lenderType");
        lenderEntityInDb.setLenderType(dataService.getLenderTypeById(lender.getLenderTypeId()));
        return lenderRepository.save(lenderEntityInDb);
    }

    public void deleteLender(Integer lenderId) {
        dataService.getLenderById(lenderId);
        lenderRepository.deleteById(lenderId);
    }
}

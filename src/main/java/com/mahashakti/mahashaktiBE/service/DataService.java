package com.mahashakti.mahashaktiBE.service;

import com.mahashakti.mahashaktiBE.entities.MaterialEntity;
import com.mahashakti.mahashaktiBE.entities.OperationalExpenseItemEntity;
import com.mahashakti.mahashaktiBE.entities.UnitEntity;
import com.mahashakti.mahashaktiBE.entities.VendorEntity;
import com.mahashakti.mahashaktiBE.entities.MaterialStockEntity;
import com.mahashakti.mahashaktiBE.entities.ShedEntity;
import com.mahashakti.mahashaktiBE.entities.EggTypeEntity;
import com.mahashakti.mahashaktiBE.entities.AdditionalRevenueTypeEntity;
import com.mahashakti.mahashaktiBE.entities.PartnerEntity;
import com.mahashakti.mahashaktiBE.entities.EggStockChangeCategoryEntity;
import com.mahashakti.mahashaktiBE.entities.PaymentModeEntity;
import com.mahashakti.mahashaktiBE.entities.LenderTypeEntity;
import com.mahashakti.mahashaktiBE.entities.LenderEntity;
import com.mahashakti.mahashaktiBE.exception.MismatchException;
import com.mahashakti.mahashaktiBE.exception.ResourceNotFoundException;
import com.mahashakti.mahashaktiBE.repository.MaterialRepository;
import com.mahashakti.mahashaktiBE.repository.OperationalExpenseItemRepository;
import com.mahashakti.mahashaktiBE.repository.UnitRepository;
import com.mahashakti.mahashaktiBE.repository.VendorRepository;
import com.mahashakti.mahashaktiBE.repository.MaterialStockRepository;
import com.mahashakti.mahashaktiBE.repository.ShedsRepository;
import com.mahashakti.mahashaktiBE.repository.EggTypeRepository;
import com.mahashakti.mahashaktiBE.repository.AdditionalRevenueTypeRepository;
import com.mahashakti.mahashaktiBE.repository.PartnerRepository;
import com.mahashakti.mahashaktiBE.repository.EggStockChangeCategoryRepository;
import com.mahashakti.mahashaktiBE.repository.PaymentModeRepository;
import com.mahashakti.mahashaktiBE.repository.LenderTypeRepository;
import com.mahashakti.mahashaktiBE.repository.LenderRepository;
import com.mahashakti.mahashaktiBe.model.Vendor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DataService {

    private final UnitRepository unitRepository;
    private final VendorRepository vendorRepository;
    private final MaterialRepository materialRepository;
    private final OperationalExpenseItemRepository operationalExpenseItemRepository;
    private final MaterialStockRepository materialStockRepository;
    private final ShedsRepository shedsRepository;
    private final EggTypeRepository eggTypeRepository;
    private final AdditionalRevenueTypeRepository additionalRevenueTypeRepository;
    private final PartnerRepository partnerRepository;
    private final EggStockChangeCategoryRepository eggStockChangeCategoryRepository;
    private final PaymentModeRepository paymentModeRepository;
    private final LenderTypeRepository lenderTypeRepository;
    private final LenderRepository lenderRepository;


    public List<MaterialEntity> getMaterials() {
        return materialRepository.findAll();
    }

    public MaterialEntity getMaterialById(Integer materialId) {
        Optional<MaterialEntity> materialEntityOptional = materialRepository.findById(materialId);
        if(materialEntityOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Material Resource Not Found: %d", materialId));
        return materialEntityOptional.get();
    }

    public List<OperationalExpenseItemEntity> getOperationalExpenseItems() {
        return operationalExpenseItemRepository.findAll();
    }

    public OperationalExpenseItemEntity getOperationalExpenseItemsById(Integer operationalExpenseItemId) {
        Optional<OperationalExpenseItemEntity> operationalExpenseItemEntityOptional
                = operationalExpenseItemRepository.findById(operationalExpenseItemId);
        if(operationalExpenseItemEntityOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Operational Expense Item Resource Not Found: %d", operationalExpenseItemId));
        return operationalExpenseItemEntityOptional.get();    }

    public List<UnitEntity> getUnits() {
        return unitRepository.findAll();
    }

    public UnitEntity getUnitById(Integer unitId) {
        Optional<UnitEntity> unitEntityOptional = unitRepository.findById(unitId);
        if(unitEntityOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Unit Resource Not Found: %d", unitId));
        return unitEntityOptional.get();    }

    public List<VendorEntity> getVendors() {
        return vendorRepository.findAll();
    }

    public VendorEntity getVendorById(Integer vendorId) {
        Optional<VendorEntity> vendorEntityOptional = vendorRepository.findById(vendorId);
        if(vendorEntityOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Vendor Resource Not Found: %d", vendorId));
        return vendorEntityOptional.get();
    }

    public VendorEntity addVendor(Vendor vendor) {
        VendorEntity vendorEntity = new VendorEntity();
        BeanUtils.copyProperties(vendor, vendorEntity);
        return vendorRepository.save(vendorEntity);
    }


    public VendorEntity updateVendor(Integer vendorId, Vendor vendor) {

        if(!vendorId.equals(vendor.getId())) throw new MismatchException("Vendor ID Mismatch in Put Request");

        Optional<VendorEntity> unitsOptional = vendorRepository.findById(vendorId);
        if(unitsOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Vendor Resource Not Found: %d", vendorId));

        VendorEntity vendorEntity = new VendorEntity();
        BeanUtils.copyProperties(vendor, vendorEntity);
        return vendorRepository.save(vendorEntity);
    }

    public void deleteVendor(Integer vendorId) {

        Optional<VendorEntity> vendorOptional = vendorRepository.findById(vendorId);
        if(vendorOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Vendor Resource Not Found: %d", vendorId));
        vendorRepository.deleteById(vendorId);

    }

    public List<MaterialStockEntity> getMaterialStock() {
        List<MaterialStockEntity> materialStockEntityList = materialStockRepository.findAll();
        if(materialStockEntityList.isEmpty())
            throw new ResourceNotFoundException("Material Stock Resource Not Found");
        return materialStockEntityList;
    }


    public MaterialStockEntity getMaterialStockById(Integer materialId) {
        Optional<MaterialStockEntity> materialStockEntityOptional = materialStockRepository.findById(materialId);
        if(materialStockEntityOptional.isEmpty())
            throw new ResourceNotFoundException("Material Stock Resource Not Found");
        return materialStockEntityOptional.get();
    }

    public List<ShedEntity> getSheds() {
        return shedsRepository.findAll();
    }

    public ShedEntity getShedById(Integer shedId) {
        Optional<ShedEntity> optionalShedsEntity = shedsRepository.findById(shedId);
        if(optionalShedsEntity.isEmpty())
            throw new ResourceNotFoundException("Shed Resource Not Found");
        return optionalShedsEntity.get();
    }

    public List<EggTypeEntity> getEggTypes() {
        return eggTypeRepository.findAll();
    }

    public EggTypeEntity getEggTypeById(Integer eggTypeId) {
        Optional<EggTypeEntity> optionalEggTypeEntity = eggTypeRepository.findById(eggTypeId);
        if(optionalEggTypeEntity.isEmpty())
            throw new ResourceNotFoundException("Egg Type Resource Not Found");
        return optionalEggTypeEntity.get();
    }

    public List<AdditionalRevenueTypeEntity> getAdditionalRevenueTypes() {
        return additionalRevenueTypeRepository.findAll();
    }

    public AdditionalRevenueTypeEntity getAdditionalRevenueTypeById(Integer additionalRevenueTypeId) {
        Optional<AdditionalRevenueTypeEntity> optionalAdditionalRevenueTypeEntity = additionalRevenueTypeRepository.findById(additionalRevenueTypeId);
        if(optionalAdditionalRevenueTypeEntity.isEmpty())
            throw new ResourceNotFoundException(String.format("Additional Revenue Type Resource Not Found: %d", additionalRevenueTypeId));
        return optionalAdditionalRevenueTypeEntity.get();
    }

    public List<PartnerEntity> getPartners() {
        return partnerRepository.findAll();
    }

    public PartnerEntity getPartnerById(Integer partnerId) {
        Optional<PartnerEntity> partnerEntityOptional = partnerRepository.findById(partnerId);
        if (partnerEntityOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Partner Resource Not Found: %d", partnerId));
        return partnerEntityOptional.get();
    }

    public List<EggStockChangeCategoryEntity> getEggStockChangeCategories() {
        return eggStockChangeCategoryRepository.findAll();
    }

    public EggStockChangeCategoryEntity getEggStockChangeCategoryById(Integer eggStockChangeCategoryId) {
        Optional<EggStockChangeCategoryEntity> eggStockChangeCategoryEntityOptional
                = eggStockChangeCategoryRepository.findById(eggStockChangeCategoryId);
        if (eggStockChangeCategoryEntityOptional.isEmpty())
            throw new ResourceNotFoundException(
                    String.format("Egg Stock Change Category Resource Not Found: %d", eggStockChangeCategoryId));
        return eggStockChangeCategoryEntityOptional.get();
    }

    public List<PaymentModeEntity> getPaymentModes() {
        return paymentModeRepository.findAll();
    }

    public PaymentModeEntity getPaymentModeById(Integer paymentModeId) {
        Optional<PaymentModeEntity> paymentModeEntityOptional = paymentModeRepository.findById(paymentModeId);
        if (paymentModeEntityOptional.isEmpty())
            throw new ResourceNotFoundException(
                    String.format("Payment Mode Resource Not Found: %d", paymentModeId));
        return paymentModeEntityOptional.get();
    }

    public List<LenderTypeEntity> getLenderTypes() {
        return lenderTypeRepository.findAll();
    }

    public LenderTypeEntity getLenderTypeById(Integer lenderTypeId) {
        Optional<LenderTypeEntity> lenderTypeEntityOptional = lenderTypeRepository.findById(lenderTypeId);
        if (lenderTypeEntityOptional.isEmpty())
            throw new ResourceNotFoundException(
                    String.format("Lender Type Resource Not Found: %d", lenderTypeId));
        return lenderTypeEntityOptional.get();
    }

    public List<LenderEntity> getLenders() {
        return lenderRepository.findAll();
    }

    public LenderEntity getLenderById(Integer lenderId) {
        Optional<LenderEntity> lenderEntityOptional = lenderRepository.findById(lenderId);
        if (lenderEntityOptional.isEmpty())
            throw new ResourceNotFoundException(
                    String.format("Lender Resource Not Found: %d", lenderId));
        return lenderEntityOptional.get();
    }

}

package com.mahashakti.mahashaktiBE.controller;

import com.mahashakti.mahashaktiBE.entities.MaterialEntity;
import com.mahashakti.mahashaktiBE.entities.OperationalExpenseItemEntity;
import com.mahashakti.mahashaktiBE.entities.UnitEntity;
import com.mahashakti.mahashaktiBE.entities.VendorEntity;
import com.mahashakti.mahashaktiBE.entities.ShedEntity;
import com.mahashakti.mahashaktiBE.entities.EggTypeEntity;
import com.mahashakti.mahashaktiBE.entities.AdditionalRevenueTypeEntity;
import com.mahashakti.mahashaktiBE.entities.PartnerEntity;
import com.mahashakti.mahashaktiBE.entities.EggStockChangeCategoryEntity;
import com.mahashakti.mahashaktiBE.entities.PaymentModeEntity;
import com.mahashakti.mahashaktiBE.entities.LenderTypeEntity;
import com.mahashakti.mahashaktiBE.entities.LenderEntity;
import com.mahashakti.mahashaktiBE.service.DataService;
import com.mahashakti.mahashaktiBE.utils.Helper;
import com.mahashakti.mahashaktiBe.api.DataApi;
import com.mahashakti.mahashaktiBe.model.MahashaktiResponse;
import com.mahashakti.mahashaktiBe.model.Vendor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequiredArgsConstructor
public class DataController implements DataApi {


    private final DataService dataService;


    @Override
    public ResponseEntity<MahashaktiResponse> getDataMaterial() {

        List<MaterialEntity> materialEntityList = dataService.getMaterials();

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Material Fetched", "SUCCESS", materialEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getDataMaterialMaterialId(Integer materialId) {
        MaterialEntity materialEntity = dataService.getMaterialById(materialId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Material Fetched", "SUCCESS", materialEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getDataOperationalExpenseItems() {
        List<OperationalExpenseItemEntity> operationalExpenseItemEntityList = dataService.getOperationalExpenseItems();

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Material Fetched", "SUCCESS", operationalExpenseItemEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getDataOperationalExpenseItemsItemId(Integer operationalExpenseItemId) {
        OperationalExpenseItemEntity operationalExpenseItemEntity = dataService.getOperationalExpenseItemsById(operationalExpenseItemId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Material Fetched", "SUCCESS", operationalExpenseItemEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }


    @Override
    public ResponseEntity<MahashaktiResponse> getDataUnits() {
        List<UnitEntity> unitEntityList = dataService.getUnits();

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Material Fetched", "SUCCESS", unitEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getDataUnitsUnitId(Integer unitId) {
        UnitEntity unitEntity = dataService.getUnitById(unitId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Material Fetched", "SUCCESS", unitEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }


    @Override
    public ResponseEntity<MahashaktiResponse> getDataVendors() {
        List<VendorEntity> vendorEntityList = dataService.getVendors();

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Material FetchedD", "SUCCESS", vendorEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getDataVendorsVendorId(Integer vendorId) {
        VendorEntity vendorEntity = dataService.getVendorById(vendorId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Material Fetched", "SUCCESS", vendorEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> postAddVendor(Vendor vendor) {
        VendorEntity vendorEntity = dataService.addVendor(vendor);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE201", "Vendor ADDED", "SUCCESS", vendorEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> putVendorVendorId(Integer vendorId, Vendor vendor) {
        VendorEntity vendorEntity = dataService.updateVendor(vendorId, vendor);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE202", "Vendor UPDATED", "SUCCESS", vendorEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.ACCEPTED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> deleteVendorVendorId(Integer vendorId) {
        dataService.deleteVendor(vendorId);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Vendor DELETED", "SUCCESS", null);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getSheds() {
        List<ShedEntity> shedEntityList = dataService.getSheds();

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Sheds Fetched", "SUCCESS", shedEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getShed(Integer shedId) {
        ShedEntity shedEntity = dataService.getShedById(shedId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Sheds Fetched", "SUCCESS", shedEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getEggTypes() {
        List<EggTypeEntity> eggTypeEntityList = dataService.getEggTypes();

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Egg Types Fetched", "SUCCESS", eggTypeEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getEggTypeById(Integer eggTypeId) {
        EggTypeEntity eggTypeEntity = dataService.getEggTypeById(eggTypeId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Egg Type Fetched", "SUCCESS", eggTypeEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getAdditionalRevenueTypes() {
        List<AdditionalRevenueTypeEntity> additionalRevenueTypeEntityList = dataService.getAdditionalRevenueTypes();

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Additional Revenue Types Fetched", "SUCCESS", additionalRevenueTypeEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getAdditionalRevenueTypeById(Integer additionalRevenueTypeId) {
        AdditionalRevenueTypeEntity additionalRevenueTypeEntity = dataService.getAdditionalRevenueTypeById(additionalRevenueTypeId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Additional Revenue Type Fetched", "SUCCESS", additionalRevenueTypeEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getDataPartners() {
        List<PartnerEntity> partnerEntityList = dataService.getPartners();

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Partners Fetched", "SUCCESS", partnerEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getDataPartnersPartnerId(Integer partnerId) {
        PartnerEntity partnerEntity = dataService.getPartnerById(partnerId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Partner Fetched", "SUCCESS", partnerEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getDataEggStockChangeCategories() {
        List<EggStockChangeCategoryEntity> eggStockChangeCategoryEntityList
                = dataService.getEggStockChangeCategories();

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Egg Stock Change Categories Fetched", "SUCCESS", eggStockChangeCategoryEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getDataEggStockChangeCategoriesEggStockChangeCategoryId(
            Integer eggStockChangeCategoryId) {
        EggStockChangeCategoryEntity eggStockChangeCategoryEntity
                = dataService.getEggStockChangeCategoryById(eggStockChangeCategoryId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Egg Stock Change Category Fetched", "SUCCESS", eggStockChangeCategoryEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getDataPaymentModes() {
        List<PaymentModeEntity> paymentModeEntityList = dataService.getPaymentModes();

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Payment Modes Fetched", "SUCCESS", paymentModeEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getDataPaymentModesPaymentModeId(Integer paymentModeId) {
        PaymentModeEntity paymentModeEntity = dataService.getPaymentModeById(paymentModeId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Payment Mode Fetched", "SUCCESS", paymentModeEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getDataLenderTypes() {
        List<LenderTypeEntity> lenderTypeEntityList = dataService.getLenderTypes();

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Lender Types Fetched", "SUCCESS", lenderTypeEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getDataLenderTypesLenderTypeId(Integer lenderTypeId) {
        LenderTypeEntity lenderTypeEntity = dataService.getLenderTypeById(lenderTypeId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Lender Type Fetched", "SUCCESS", lenderTypeEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getDataLenders() {
        List<LenderEntity> lenderEntityList = dataService.getLenders();

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Lenders Fetched", "SUCCESS", lenderEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getDataLendersLenderId(Integer lenderId) {
        LenderEntity lenderEntity = dataService.getLenderById(lenderId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Lender Fetched", "SUCCESS", lenderEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

}

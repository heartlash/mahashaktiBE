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
import com.mahashakti.mahashaktiBE.service.AdminService;
import com.mahashakti.mahashaktiBE.utils.Helper;
import com.mahashakti.mahashaktiBe.api.AdminApi;
import com.mahashakti.mahashaktiBe.model.Material;
import com.mahashakti.mahashaktiBe.model.Vendor;
import com.mahashakti.mahashaktiBe.model.Unit;
import com.mahashakti.mahashaktiBe.model.OperationalExpenseItem;
import com.mahashakti.mahashaktiBe.model.MahashaktiResponse;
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
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Slf4j
public class AdminController implements AdminApi {

    private final AdminService adminService;


    @Override
    public ResponseEntity<MahashaktiResponse> postAdminAddUnit(Unit unit) {
        UnitEntity unitEntity = adminService.addUnit(unit);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE201", "UNIT ADDED", "SUCCESS", unitEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> putAdminUnitUnitId(Integer unitId, Unit unit) {
        UnitEntity unitEntity = adminService.updateUnit(unitId, unit);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE202", "UNIT UPDATED", "SUCCESS", unitEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.ACCEPTED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> deleteAdminUnitUnitId(Integer unitId) {
        adminService.deleteUnit(unitId);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "UNIT DELETED", "SUCCESS", null);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> postAdminAddMaterial(Material material) {
        MaterialEntity materialEntity = adminService.addMaterial(material);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE201", "Material ADDED", "SUCCESS", materialEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> putAdminMaterialMaterialId(Integer materialId, Material material) {
        MaterialEntity materialEntity = adminService.updateMaterial(materialId, material);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE202", "Material UPDATED", "SUCCESS", materialEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.ACCEPTED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> deleteAdminRemoveMaterial(Integer materialId) {
        adminService.deleteMaterial(materialId);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Material DELETED", "SUCCESS", null);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> postAdminAddOperationalExpenseItem(OperationalExpenseItem operationalExpenseItem) {
        OperationalExpenseItemEntity operationalExpenseItemEntity = adminService.addOperationalExpenseItem(operationalExpenseItem);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE201", "Operational Expense Item ADDED", "SUCCESS", operationalExpenseItemEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> putAdminOperationalExpenseItemItemId(Integer itemId, OperationalExpenseItem operationalExpenseItem) {
        OperationalExpenseItemEntity operationalExpenseItemEntity = adminService.updateOperationalExpenseItem(itemId, operationalExpenseItem);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE202", "Operational Expense Item UPDATED", "SUCCESS", operationalExpenseItemEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.ACCEPTED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> deleteAdminOperationalExpenseItemItemId(Integer itemId) {
        adminService.deleteOperationalExpenseItem(itemId);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Operational Expense Item DELETED", "SUCCESS", null);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> postShed(Shed shed) {
        ShedEntity shedEntity = adminService.addShed(shed);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE201", "Shed ADDED", "SUCCESS", shedEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> putShed(Integer shedId, Shed shed) {
        ShedEntity shedEntity = adminService.updateShed(shedId, shed);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE202", "Shed UPDATED", "SUCCESS", shedEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.ACCEPTED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> deleteShed(Integer shedId) {
        adminService.deleteShed(shedId);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Shed DELETED", "SUCCESS", null);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> postEggType(EggType eggType) {
        EggTypeEntity eggTypeEntity = adminService.addEggType(eggType);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE201", "EggType ADDED", "SUCCESS", eggTypeEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> putEggType(Integer eggTypeId, EggType eggType) {
        EggTypeEntity eggTypeEntity = adminService.updateEggType(eggTypeId, eggType);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE202", "EggType UPDATED", "SUCCESS", eggTypeEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.ACCEPTED);        
    }

    @Override
    public ResponseEntity<MahashaktiResponse> deleteEggType(Integer eggTypeId) {
        return AdminApi.super.deleteEggType(eggTypeId);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> postAdditionalRevenueType(AdditionalRevenueType additionalRevenueType) {
        AdditionalRevenueTypeEntity additionalRevenueTypeEntity = adminService.addAdditionalRevenueType(additionalRevenueType);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE201", "Additional Revenue Type ADDED", "SUCCESS", additionalRevenueTypeEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> putAdditionalRevenueType(Integer additionalRevenueTypeId, AdditionalRevenueType additionalRevenueType) {
        AdditionalRevenueTypeEntity additionalRevenueTypeEntity = adminService.updateAdditionalRevenueType(additionalRevenueTypeId, additionalRevenueType);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE202", "Additional Revenue Type UPDATED", "SUCCESS", additionalRevenueTypeEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.ACCEPTED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> deleteAdditionalRevenueType(Integer additionalRevenueTypeId) {
        adminService.deleteAdditionalRevenueType(additionalRevenueTypeId);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Additional Revenue Type DELETED", "SUCCESS", null);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> postAdminAddPartner(Partner partner) {
        PartnerEntity partnerEntity = adminService.addPartner(partner);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE201", "Partner ADDED", "SUCCESS", partnerEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> putAdminPartnerPartnerId(Integer partnerId, Partner partner) {
        PartnerEntity partnerEntity = adminService.updatePartner(partnerId, partner);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE202", "Partner UPDATED", "SUCCESS", partnerEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.ACCEPTED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> deleteAdminPartnerPartnerId(Integer partnerId) {
        adminService.deletePartner(partnerId);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Partner DELETED", "SUCCESS", null);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> postAdminAddEggStockChangeCategory(
            EggStockChangeCategory eggStockChangeCategory) {
        EggStockChangeCategoryEntity eggStockChangeCategoryEntity
                = adminService.addEggStockChangeCategory(eggStockChangeCategory);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE201", "Egg Stock Change Category ADDED", "SUCCESS", eggStockChangeCategoryEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> putAdminEggStockChangeCategoryEggStockChangeCategoryId(
            Integer eggStockChangeCategoryId, EggStockChangeCategory eggStockChangeCategory) {
        EggStockChangeCategoryEntity eggStockChangeCategoryEntity
                = adminService.updateEggStockChangeCategory(eggStockChangeCategoryId, eggStockChangeCategory);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE202", "Egg Stock Change Category UPDATED", "SUCCESS", eggStockChangeCategoryEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.ACCEPTED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> deleteAdminEggStockChangeCategoryEggStockChangeCategoryId(
            Integer eggStockChangeCategoryId) {
        adminService.deleteEggStockChangeCategory(eggStockChangeCategoryId);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Egg Stock Change Category DELETED", "SUCCESS", null);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> postAdminAddPaymentMode(PaymentMode paymentMode) {
        PaymentModeEntity paymentModeEntity = adminService.addPaymentMode(paymentMode);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE201", "Payment Mode ADDED", "SUCCESS", paymentModeEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> putAdminPaymentModePaymentModeId(
            Integer paymentModeId, PaymentMode paymentMode) {
        PaymentModeEntity paymentModeEntity = adminService.updatePaymentMode(paymentModeId, paymentMode);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE202", "Payment Mode UPDATED", "SUCCESS", paymentModeEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.ACCEPTED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> deleteAdminPaymentModePaymentModeId(Integer paymentModeId) {
        adminService.deletePaymentMode(paymentModeId);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Payment Mode DELETED", "SUCCESS", null);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> postAdminAddLenderType(LenderType lenderType) {
        LenderTypeEntity lenderTypeEntity = adminService.addLenderType(lenderType);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE201", "Lender Type ADDED", "SUCCESS", lenderTypeEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> putAdminLenderTypeLenderTypeId(
            Integer lenderTypeId, LenderType lenderType) {
        LenderTypeEntity lenderTypeEntity = adminService.updateLenderType(lenderTypeId, lenderType);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE202", "Lender Type UPDATED", "SUCCESS", lenderTypeEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.ACCEPTED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> deleteAdminLenderTypeLenderTypeId(Integer lenderTypeId) {
        adminService.deleteLenderType(lenderTypeId);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Lender Type DELETED", "SUCCESS", null);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> postAdminAddLender(Lender lender) {
        LenderEntity lenderEntity = adminService.addLender(lender);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE201", "Lender ADDED", "SUCCESS", lenderEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> putAdminLenderLenderId(Integer lenderId, Lender lender) {
        LenderEntity lenderEntity = adminService.updateLender(lenderId, lender);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE202", "Lender UPDATED", "SUCCESS", lenderEntity);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.ACCEPTED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> deleteAdminLenderLenderId(Integer lenderId) {
        adminService.deleteLender(lenderId);
        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Lender DELETED", "SUCCESS", null);
        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }
}

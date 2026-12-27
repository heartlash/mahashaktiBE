package com.mahashakti.mahashaktiBE.controller;

import com.mahashakti.mahashaktiBE.entities.EggSaleEntity;
import com.mahashakti.mahashaktiBE.service.EggSaleService;
import com.mahashakti.mahashaktiBE.utils.Helper;
import com.mahashakti.mahashaktiBe.api.EggSaleApi;
import com.mahashakti.mahashaktiBe.model.EggSale;
import com.mahashakti.mahashaktiBe.model.EggSaleCredit;
import com.mahashakti.mahashaktiBe.model.MahashaktiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class EggSaleController implements EggSaleApi {

    private final EggSaleService eggSaleService;

    @Override
    public ResponseEntity<MahashaktiResponse> getEggSales(Date startDate, Date endDate, Integer vendorId,
                                                          Boolean paid, Integer eggTypeId) {
        List<EggSaleEntity> eggSaleEntityList = eggSaleService
                .getAllEggSales(startDate, endDate, vendorId, paid, eggTypeId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Egg Sales FETCHED", "SUCCESS", eggSaleEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> postEggSale(EggSale eggSale) {
        EggSaleEntity eggSaleEntity = eggSaleService.postEggSale(eggSale);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE201", "Egg Sale CREATED", "SUCCESS", eggSaleEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getEggSaleById(UUID eggSaleId) {
        EggSaleEntity eggSaleEntity = eggSaleService.getEggSaleById(eggSaleId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Egg Sale FETCHED", "SUCCESS", eggSaleEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> putEggSale(UUID eggSaleId, EggSale eggSale) {
        EggSaleEntity eggSaleEntity = eggSaleService.putEggSaleById(eggSaleId, eggSale);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE202", "Egg Sale UPDATED", "SUCCESS", eggSaleEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.ACCEPTED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> deleteEggSale(UUID eggSaleId) {
        eggSaleService.deleteEggSaleById(eggSaleId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Egg Sale DELETED", "SUCCESS", null);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getEggSaleLatest() {
        List<EggSaleEntity> eggSaleEntityList = eggSaleService.getEggSaleLatest();

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Latest Egg Sale Fetched", "SUCCESS", eggSaleEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getEggSaleCredits() {
        List<EggSaleCredit> eggSaleCredits = eggSaleService.getCredits();

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Credits Fetched", "SUCCESS", eggSaleCredits);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

}

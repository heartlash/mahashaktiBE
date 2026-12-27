package com.mahashakti.mahashaktiBE.controller;

import com.mahashakti.mahashaktiBE.entities.AdditionalRevenueEntity;
import com.mahashakti.mahashaktiBE.entities.EggSaleEntity;
import com.mahashakti.mahashaktiBE.service.AdditionalRevenueService;
import com.mahashakti.mahashaktiBE.utils.Helper;
import com.mahashakti.mahashaktiBe.api.AdditionalRevenueApi;
import com.mahashakti.mahashaktiBe.model.MahashaktiResponse;
import com.mahashakti.mahashaktiBe.model.AdditionalRevenue;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class AdditionalRevenueController implements AdditionalRevenueApi {

    private final AdditionalRevenueService additionalRevenueService;

    @Override
    public ResponseEntity<MahashaktiResponse> getAdditionalRevenues(Date startDate, Date endDate, Integer vendorId,
                                                                Integer additionalRevenueTypeId) {
        List<AdditionalRevenueEntity> additionalRevenueEntityList = additionalRevenueService
                .getAllAdditionalRevenues(startDate, endDate, additionalRevenueTypeId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Additional Revenues FETCHED", "SUCCESS", additionalRevenueEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> postAdditionalRevenue(AdditionalRevenue additionalRevenue) {
        AdditionalRevenueEntity additionalRevenueEntity = additionalRevenueService.postAdditionalRevenue(additionalRevenue);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE201", "Additional Revenue CREATED", "SUCCESS", additionalRevenueEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getAdditionalRevenueById(UUID additionalRevenueId) {
        AdditionalRevenueEntity additionalRevenueEntity = additionalRevenueService.getAdditionalRevenueById(additionalRevenueId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Additional Revenue FETCHED", "SUCCESS", additionalRevenueEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> putAdditionalRevenue(UUID additionalRevenueId, AdditionalRevenue additionalRevenue) {
        AdditionalRevenueEntity additionalRevenueEntity = additionalRevenueService
                .putAdditionalRevenueById(additionalRevenueId, additionalRevenue);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE202", "Additional Revenue UPDATED", "SUCCESS", additionalRevenueEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.ACCEPTED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> deleteAdditionalRevenue(UUID additionalRevenueId) {
        additionalRevenueService.deleteAdditionalRevenueById(additionalRevenueId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Additional Revenue DELETED", "SUCCESS", null);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getAdditionalRevenueLatest() {
        List<AdditionalRevenueEntity> additionalRevenueEntityList = additionalRevenueService.getAdditionalRevenueLatest();

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Latest Additional Revenue Fetched", "SUCCESS", additionalRevenueEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

}

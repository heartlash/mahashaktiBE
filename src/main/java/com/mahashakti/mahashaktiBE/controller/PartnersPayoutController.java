package com.mahashakti.mahashaktiBE.controller;

import com.mahashakti.mahashaktiBE.entities.PartnersPayoutEntity;
import com.mahashakti.mahashaktiBE.service.PartnersPayoutService;
import com.mahashakti.mahashaktiBE.utils.Helper;
import com.mahashakti.mahashaktiBe.api.PartnersPayoutApi;
import com.mahashakti.mahashaktiBe.model.MahashaktiResponse;
import com.mahashakti.mahashaktiBe.model.PartnersPayout;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class PartnersPayoutController implements PartnersPayoutApi {

    private final PartnersPayoutService partnersPayoutService;

    @Override
    public ResponseEntity<MahashaktiResponse> getPartnersPayouts(Date startDate, Date endDate, Integer partnerId) {
        List<PartnersPayoutEntity> partnersPayoutEntityList = partnersPayoutService
                .getAllPartnersPayouts(startDate, endDate, partnerId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Partners Payouts FETCHED", "SUCCESS", partnersPayoutEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> postPartnersPayout(PartnersPayout partnersPayout) {
        PartnersPayoutEntity partnersPayoutEntity = partnersPayoutService.postPartnersPayout(partnersPayout);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE201", "Partners Payout CREATED", "SUCCESS", partnersPayoutEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getPartnersPayoutById(UUID partnersPayoutId) {
        PartnersPayoutEntity partnersPayoutEntity = partnersPayoutService.getPartnersPayoutById(partnersPayoutId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Partners Payout FETCHED", "SUCCESS", partnersPayoutEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> putPartnersPayout(UUID partnersPayoutId, PartnersPayout partnersPayout) {
        PartnersPayoutEntity partnersPayoutEntity = partnersPayoutService
                .putPartnersPayoutById(partnersPayoutId, partnersPayout);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE202", "Partners Payout UPDATED", "SUCCESS", partnersPayoutEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.ACCEPTED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> deletePartnersPayout(UUID partnersPayoutId) {
        partnersPayoutService.deletePartnersPayoutById(partnersPayoutId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Partners Payout DELETED", "SUCCESS", null);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

}

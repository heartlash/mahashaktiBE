package com.mahashakti.mahashaktiBE.service;

import com.mahashakti.mahashaktiBE.entities.PartnersPayoutEntity;
import com.mahashakti.mahashaktiBE.entities.PaymentModeEntity;
import com.mahashakti.mahashaktiBE.exception.MismatchException;
import com.mahashakti.mahashaktiBE.exception.ResourceNotFoundException;
import com.mahashakti.mahashaktiBE.repository.PartnersPayoutRepository;
import com.mahashakti.mahashaktiBe.model.PartnersPayout;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PartnersPayoutService {

    private final PartnersPayoutRepository partnersPayoutRepository;
    private final DataService dataService;

    public List<PartnersPayoutEntity> getAllPartnersPayouts(Date startDate, Date endDate, Integer partnerId) {
        if (Objects.isNull(partnerId))
            return partnersPayoutRepository.findByPayoutDateBetweenOrderByPayoutDateDesc(startDate, endDate);
        return partnersPayoutRepository.findByPayoutDateBetweenAndPartnerIdOrderByPayoutDateDesc(startDate, endDate, partnerId);
    }

    @Transactional
    public PartnersPayoutEntity postPartnersPayout(PartnersPayout partnersPayout) {
        PartnersPayoutEntity partnersPayoutEntity = new PartnersPayoutEntity();
        BeanUtils.copyProperties(partnersPayout, partnersPayoutEntity);

        partnersPayoutEntity.setPaymentMode(dataService.getPaymentModeById(partnersPayout.getPaymentModeId()));
        partnersPayoutEntity.setPartner(dataService.getPartnerById(partnersPayout.getPartnerId()));

        return partnersPayoutRepository.save(partnersPayoutEntity);
    }

    public PartnersPayoutEntity getPartnersPayoutById(UUID partnersPayoutId) {
        Optional<PartnersPayoutEntity> partnersPayoutEntityOptional = partnersPayoutRepository.findById(partnersPayoutId);
        if (partnersPayoutEntityOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Partners Payout Resource Not Found: %s", partnersPayoutId));

        return partnersPayoutEntityOptional.get();
    }

    @Transactional
    public PartnersPayoutEntity putPartnersPayoutById(UUID partnersPayoutId, PartnersPayout partnersPayout) {
        if (!partnersPayoutId.equals(partnersPayout.getId()))
            throw new MismatchException("Partners Payout Resource ID Mismatch in Put Request");

        PartnersPayoutEntity partnersPayoutEntityInDb = getPartnersPayoutById(partnersPayoutId);

        BeanUtils.copyProperties(partnersPayout, partnersPayoutEntityInDb, "createdBy", "createdAt");

        if(!partnersPayout.getPaymentModeId().equals(partnersPayoutEntityInDb.getPaymentMode().getId()))
            partnersPayoutEntityInDb.setPaymentMode(dataService.getPaymentModeById(partnersPayout.getPaymentModeId()));

        return partnersPayoutRepository.save(partnersPayoutEntityInDb);
    }


    @Transactional
    public void deletePartnersPayoutById(UUID partnersPayoutId) {
        PartnersPayoutEntity partnersPayoutEntity = getPartnersPayoutById(partnersPayoutId);
        partnersPayoutRepository.delete(partnersPayoutEntity);
    }

}

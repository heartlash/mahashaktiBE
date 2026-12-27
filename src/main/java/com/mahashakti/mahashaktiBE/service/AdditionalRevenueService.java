package com.mahashakti.mahashaktiBE.service;

import com.mahashakti.mahashaktiBE.entities.AdditionalRevenueEntity;
import com.mahashakti.mahashaktiBE.exception.MismatchException;
import com.mahashakti.mahashaktiBE.exception.ResourceNotFoundException;
import com.mahashakti.mahashaktiBE.repository.AdditionalRevenueRepository;
import com.mahashakti.mahashaktiBe.model.AdditionalRevenue;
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
public class AdditionalRevenueService {

    private final AdditionalRevenueRepository additionalRevenueRepository;
    private final DataService dataService;

    public List<AdditionalRevenueEntity> getAllAdditionalRevenues(Date startDate, Date endDate, Integer additionalRevenueTypeId) {

        if(Objects.isNull(additionalRevenueTypeId)) {
            return additionalRevenueRepository.findBySaleDateBetweenOrderBySaleDateAsc(startDate, endDate);
        }
        return additionalRevenueRepository.findBySaleDateBetweenAndAdditionalRevenueTypeIdOrderBySaleDateAsc(startDate, endDate, additionalRevenueTypeId);
    }

    @Transactional
    public AdditionalRevenueEntity postAdditionalRevenue(AdditionalRevenue additionalRevenue) {

        AdditionalRevenueEntity additionalRevenueEntity = new AdditionalRevenueEntity();
        BeanUtils.copyProperties(additionalRevenue, additionalRevenueEntity);

        additionalRevenueEntity.setAdditionalRevenueType(
                dataService.getAdditionalRevenueTypeById(additionalRevenue.getAdditionalRevenueTypeId()));
        additionalRevenueEntity.setVendor(dataService.getVendorById(additionalRevenue.getVendorId()));

        return additionalRevenueRepository.save(additionalRevenueEntity);
    }

    public AdditionalRevenueEntity getAdditionalRevenueById(UUID additionalRevenueId) {
        Optional<AdditionalRevenueEntity> additionalRevenueEntityOptional = additionalRevenueRepository.findById(additionalRevenueId);
        if (additionalRevenueEntityOptional.isEmpty())
            throw new ResourceNotFoundException(String.format("Additional Revenue Resource Not Found %s", additionalRevenueId));

        return additionalRevenueEntityOptional.get();
    }

    @Transactional
    public AdditionalRevenueEntity putAdditionalRevenueById(UUID additionalRevenueId, AdditionalRevenue additionalRevenue) {

        if (!additionalRevenueId.equals(additionalRevenue.getId()))
            throw new MismatchException("Additional Revenue Resource ID Mismatch in Put Request");

        AdditionalRevenueEntity additionalRevenueEntityInDb = getAdditionalRevenueById(additionalRevenueId);
        Integer originalVendorId = additionalRevenueEntityInDb.getVendor().getId();

        BeanUtils.copyProperties(additionalRevenue, additionalRevenueEntityInDb, "createdBy", "createdAt");

        if (!Objects.equals(additionalRevenue.getAdditionalRevenueTypeId(), additionalRevenueEntityInDb.getAdditionalRevenueType().getId()))
            additionalRevenueEntityInDb.setAdditionalRevenueType(
                dataService.getAdditionalRevenueTypeById(additionalRevenue.getAdditionalRevenueTypeId()));

        if (!Objects.equals(additionalRevenue.getVendorId(), originalVendorId))
            additionalRevenueEntityInDb.setVendor(dataService.getVendorById(additionalRevenue.getVendorId()));

        return additionalRevenueRepository.save(additionalRevenueEntityInDb);
    }

    @Transactional
    public void deleteAdditionalRevenueById(UUID additionalRevenueId) {
        AdditionalRevenueEntity additionalRevenueEntity = getAdditionalRevenueById(additionalRevenueId);
        additionalRevenueRepository.delete(additionalRevenueEntity);
    }

    public List<AdditionalRevenueEntity> getAdditionalRevenueLatest() {
        Optional<AdditionalRevenueEntity> additionalRevenueEntityLatest = additionalRevenueRepository.findTopByOrderBySaleDateDesc();
        if(additionalRevenueEntityLatest.isEmpty())
            throw new ResourceNotFoundException("Latest Sale Resource Not Found %s");

        return getAllAdditionalRevenues(additionalRevenueEntityLatest.get().getSaleDate(), additionalRevenueEntityLatest.get().getSaleDate(), null);
    }
}

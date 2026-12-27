package com.mahashakti.mahashaktiBE.repository;

import com.mahashakti.mahashaktiBE.entities.AdditionalRevenueEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AdditionalRevenueRepository extends JpaRepository<AdditionalRevenueEntity, UUID>, JpaSpecificationExecutor<AdditionalRevenueEntity> {
    Optional<AdditionalRevenueEntity> findTopByOrderBySaleDateDesc();
    List<AdditionalRevenueEntity> findBySaleDateBetween(Date startDate, Date endDate);
    List<AdditionalRevenueEntity> findBySaleDateBetweenOrderBySaleDateAsc(Date startDate, Date endDate);
    List<AdditionalRevenueEntity> findBySaleDateBetweenAndAdditionalRevenueTypeIdOrderBySaleDateAsc(Date startDate, Date endDate, Integer additionalRevenueTypeId);
}

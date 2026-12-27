package com.mahashakti.mahashaktiBE.repository;

import com.mahashakti.mahashaktiBE.entities.EggSaleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;
import java.util.List;

@Repository
public interface EggSaleRepository extends JpaRepository<EggSaleEntity, UUID>, JpaSpecificationExecutor<EggSaleEntity> {
    List<EggSaleEntity> findBySaleDateBetween(Date startDate, Date endDate);
    List<EggSaleEntity> findByPaid(Boolean paid);
    List<EggSaleEntity> findByVendorIdAndPaidOrderByCreatedAtAsc(Integer vendorId, Boolean paid);
    List<EggSaleEntity> findBySaleDateBetweenOrderBySaleDateAsc(Date startDate, Date endDate);
    List<EggSaleEntity> findBySaleDateBetweenAndVendorIdAndEggTypeIdOrderBySaleDateAsc(Date startDate, Date endDate, Integer vendorId, Integer eggTypeId);
    List<EggSaleEntity> findBySaleDateBetweenAndVendorIdAndPaidAndEggTypeIdOrderBySaleDateAsc(Date startDate, Date endDate, Integer vendorId, Boolean paid, Integer eggTypeId);
    List<EggSaleEntity> findBySaleDateBetweenAndPaidAndEggTypeIdOrderBySaleDateAsc(Date startDate, Date endDate, Boolean paid, Integer eggTypeId);
    Optional<EggSaleEntity> findTopByOrderBySaleDateDesc();
    List<EggSaleEntity> findByVendorIdAndPaidAmountGreaterThanOrderByCreatedAtDesc(Integer vendorId, BigDecimal amount);
    List<EggSaleEntity> findByPaidAmountGreaterThan(BigDecimal amount);
    List<EggSaleEntity> findBySaleDateBetweenAndEggTypeIdOrderBySaleDateAsc(Date startDate, Date endDate, Integer eggTypeId);
}

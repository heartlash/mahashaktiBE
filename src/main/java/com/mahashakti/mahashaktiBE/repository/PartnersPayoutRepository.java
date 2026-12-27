package com.mahashakti.mahashaktiBE.repository;

import com.mahashakti.mahashaktiBE.entities.PartnersPayoutEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Repository
public interface PartnersPayoutRepository extends JpaRepository<PartnersPayoutEntity, UUID> {
    List<PartnersPayoutEntity> findAllByOrderByPayoutDateDesc();
    List<PartnersPayoutEntity> findByPartnerIdOrderByPayoutDateDesc(Integer partnerId);
    List<PartnersPayoutEntity> findByPayoutDateBetweenOrderByPayoutDateDesc(Date startDate, Date endDate);
    List<PartnersPayoutEntity> findByPayoutDateBetweenAndPartnerIdOrderByPayoutDateDesc(Date startDate, Date endDate, Integer partnerId);
}

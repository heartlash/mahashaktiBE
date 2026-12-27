package com.mahashakti.mahashaktiBE.repository;

import com.mahashakti.mahashaktiBE.entities.PartnerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PartnerRepository extends JpaRepository<PartnerEntity, Integer> {
}

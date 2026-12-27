package com.mahashakti.mahashaktiBE.repository;

import com.mahashakti.mahashaktiBE.entities.AdditionalRevenueTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdditionalRevenueTypeRepository extends JpaRepository<AdditionalRevenueTypeEntity, Integer> {

}

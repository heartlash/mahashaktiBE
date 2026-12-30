package com.mahashakti.mahashaktiBE.repository;

import com.mahashakti.mahashaktiBE.entities.LenderTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LenderTypeRepository extends JpaRepository<LenderTypeEntity, Integer> {
}

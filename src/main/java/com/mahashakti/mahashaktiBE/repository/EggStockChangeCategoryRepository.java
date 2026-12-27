package com.mahashakti.mahashaktiBE.repository;

import com.mahashakti.mahashaktiBE.entities.EggStockChangeCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EggStockChangeCategoryRepository extends JpaRepository<EggStockChangeCategoryEntity, Integer> {
}

package com.mahashakti.mahashaktiBE.repository;

import com.mahashakti.mahashaktiBE.entities.PaymentModeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentModeRepository extends JpaRepository<PaymentModeEntity, Integer> {
}

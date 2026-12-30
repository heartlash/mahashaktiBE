package com.mahashakti.mahashaktiBE.repository;

import com.mahashakti.mahashaktiBE.entities.LoanRepaymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Repository
public interface LoanRepaymentRepository extends JpaRepository<LoanRepaymentEntity, UUID> {

    List<LoanRepaymentEntity> findByPaymentDateBetweenOrderByPaymentDateDesc(Date startDate, Date endDate);
    List<LoanRepaymentEntity> findByPaymentDateBetweenAndLenderIdOrderByPaymentDateDesc(Date startDate, Date endDate, Integer lenderId);

}
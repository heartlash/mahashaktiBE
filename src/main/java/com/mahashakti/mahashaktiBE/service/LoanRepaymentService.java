package com.mahashakti.mahashaktiBE.service;

import com.mahashakti.mahashaktiBE.entities.LoanRepaymentEntity;
import com.mahashakti.mahashaktiBE.entities.PaymentModeEntity;
import com.mahashakti.mahashaktiBE.exception.MismatchException;
import com.mahashakti.mahashaktiBE.exception.ResourceNotFoundException;
import com.mahashakti.mahashaktiBE.repository.LoanRepaymentRepository;
import com.mahashakti.mahashaktiBe.model.LoanRepayment;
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
public class LoanRepaymentService {

    private final LoanRepaymentRepository loanRepaymentRepository;
    private final DataService dataService;

    public List<LoanRepaymentEntity> getAllLoanRepayments(Date startDate, Date endDate, Integer lenderId) {
        if (Objects.isNull(lenderId))
            return loanRepaymentRepository.findByPaymentDateBetweenOrderByPaymentDateDesc(startDate, endDate);
        return loanRepaymentRepository.findByPaymentDateBetweenAndLenderIdOrderByPaymentDateDesc(
                startDate, endDate, lenderId);
    }

    @Transactional
    public LoanRepaymentEntity postLoanRepayment(LoanRepayment loanRepayment) {
        LoanRepaymentEntity loanRepaymentEntity = new LoanRepaymentEntity();
        BeanUtils.copyProperties(loanRepayment, loanRepaymentEntity);

        loanRepaymentEntity.setLender(dataService.getLenderById(loanRepayment.getLenderId()));
        loanRepaymentEntity.setPaymentMode(dataService.getPaymentModeById(loanRepayment.getPaymentModeId()));

        return loanRepaymentRepository.save(loanRepaymentEntity);
    }

    public LoanRepaymentEntity getLoanRepaymentById(UUID loanRepaymentId) {
        Optional<LoanRepaymentEntity> loanRepaymentEntityOptional = loanRepaymentRepository.findById(loanRepaymentId);
        if (loanRepaymentEntityOptional.isEmpty())
            throw new ResourceNotFoundException(
                    String.format("Loan Repayment Resource Not Found: %s", loanRepaymentId));

        return loanRepaymentEntityOptional.get();
    }

    @Transactional
    public LoanRepaymentEntity putLoanRepaymentById(UUID loanRepaymentId, LoanRepayment loanRepayment) {
        if (!loanRepaymentId.equals(loanRepayment.getId()))
            throw new MismatchException("Loan Repayment ID Mismatch in Put Request");

        LoanRepaymentEntity loanRepaymentEntityInDb = getLoanRepaymentById(loanRepaymentId);

        BeanUtils.copyProperties(loanRepayment, loanRepaymentEntityInDb, "createdBy", "createdAt");

        if(!loanRepayment.getPaymentModeId().equals(loanRepaymentEntityInDb.getPaymentMode().getId()))
            loanRepaymentEntityInDb.setPaymentMode(dataService.getPaymentModeById(loanRepayment.getPaymentModeId()));

        return loanRepaymentRepository.save(loanRepaymentEntityInDb);
    }

    @Transactional
    public void deleteLoanRepaymentById(UUID loanRepaymentId) {
        LoanRepaymentEntity loanRepaymentEntity = getLoanRepaymentById(loanRepaymentId);
        loanRepaymentRepository.delete(loanRepaymentEntity);
    }

}
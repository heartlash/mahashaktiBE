package com.mahashakti.mahashaktiBE.controller;

import com.mahashakti.mahashaktiBE.entities.LoanRepaymentEntity;
import com.mahashakti.mahashaktiBE.service.LoanRepaymentService;
import com.mahashakti.mahashaktiBE.utils.Helper;
import com.mahashakti.mahashaktiBe.api.LoanRepaymentApi;
import com.mahashakti.mahashaktiBe.model.LoanRepayment;
import com.mahashakti.mahashaktiBe.model.MahashaktiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class LoanRepaymentController implements LoanRepaymentApi {

    private final LoanRepaymentService loanRepaymentService;

    @Override
    public ResponseEntity<MahashaktiResponse> getLoanRepayments(Date startDate, Date endDate, Integer lenderId) {
        List<LoanRepaymentEntity> loanRepaymentEntityList
                = loanRepaymentService.getAllLoanRepayments(startDate, endDate, lenderId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Loan Repayments Fetched", "SUCCESS", loanRepaymentEntityList);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> postLoanRepayment(LoanRepayment loanRepayment) {
        LoanRepaymentEntity loanRepaymentEntity = loanRepaymentService.postLoanRepayment(loanRepayment);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE201", "Loan Repayment CREATED", "SUCCESS", loanRepaymentEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> getLoanRepaymentById(UUID loanRepaymentId) {
        LoanRepaymentEntity loanRepaymentEntity = loanRepaymentService.getLoanRepaymentById(loanRepaymentId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Loan Repayment Fetched", "SUCCESS", loanRepaymentEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> putLoanRepayment(UUID loanRepaymentId, LoanRepayment loanRepayment) {
        LoanRepaymentEntity loanRepaymentEntity
                = loanRepaymentService.putLoanRepaymentById(loanRepaymentId, loanRepayment);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE202", "Loan Repayment UPDATED", "SUCCESS", loanRepaymentEntity);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.ACCEPTED);
    }

    @Override
    public ResponseEntity<MahashaktiResponse> deleteLoanRepayment(UUID loanRepaymentId) {
        loanRepaymentService.deleteLoanRepaymentById(loanRepaymentId);

        MahashaktiResponse mahashaktiResponse
                = Helper.createResponse("MSBE200", "Loan Repayment DELETED", "SUCCESS", null);

        return new ResponseEntity<>(mahashaktiResponse, HttpStatus.OK);
    }

}

package org.loanapplication.loan.mapper;

import org.loanapplication.loan.dto.request.CreateLoanRequest;
import org.loanapplication.loan.dto.response.LoanResponse;
import org.loanapplication.loan.entity.LoanApplicationEntity;
import org.springframework.stereotype.Component;

@Component
public class LoanMapper {

    public LoanApplicationEntity toEntity(CreateLoanRequest request) {

        return new LoanApplicationEntity(
                request.userId(),
                request.loanAmount(),
                request.monthlyIncome(),
                request.existingMonthlyEmi(),
                request.cibilScore(),
                request.tenureInMonths(),
                request.employmentType(),
                request.loanType()
        );
    }

    public LoanResponse toResponse(LoanApplicationEntity loan) {

        return new LoanResponse(
                loan.getId(),
                loan.getUserId(),
                loan.getLoanAmount(),
                loan.getMonthlyIncome(),
                loan.getExistingMonthlyEmi(),
                loan.getCibilScore(),
                loan.getTenureInMonths(),
                loan.getEmploymentType(),
                loan.getLoanType(),
                loan.getStatus(),
                loan.getRejectionReason(),
                loan.getAppliedAt()
        );
    }
}
package org.loanapplication.loan.dto.response;

import org.loanapplication.loan.enums.EmploymentType;
import org.loanapplication.loan.enums.LoanStatus;
import org.loanapplication.loan.enums.LoanType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record LoanResponse(

        Long id,

        Long userId,

        BigDecimal loanAmount,

        BigDecimal monthlyIncome,

        BigDecimal existingMonthlyEmi,

        Integer cibilScore,

        Integer tenureInMonths,

        EmploymentType employmentType,

        LoanType loanType,

        LoanStatus status,

        String rejectionReason,

        LocalDateTime appliedAt

) {
}
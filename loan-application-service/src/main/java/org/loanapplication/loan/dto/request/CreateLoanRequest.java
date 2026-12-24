package org.loanapplication.loan.dto.request;

import jakarta.validation.constraints.*;

import org.loanapplication.loan.enums.EmploymentType;
import org.loanapplication.loan.enums.LoanType;

import java.math.BigDecimal;

public record CreateLoanRequest(

        @NotNull(message = "User ID is required")
        @Positive(message = "User ID must be positive")
        Long userId,

        @NotNull(message = "Loan amount is required")
        @Positive(message = "Loan amount must be greater than zero")
        @Digits(integer = 13, fraction = 2,
                message = "Invalid loan amount format")
        BigDecimal loanAmount,

        @NotNull(message = "Monthly income is required")
        @PositiveOrZero(message = "Monthly income cannot be negative")
        @Digits(integer = 13, fraction = 2,
                message = "Invalid monthly income format")
        BigDecimal monthlyIncome,

        @NotNull(message = "Existing monthly EMI is required")
        @PositiveOrZero(message = "Existing EMI cannot be negative")
        @Digits(integer = 13, fraction = 2,
                message = "Invalid EMI format")
        BigDecimal existingMonthlyEmi,

        @NotNull(message = "CIBIL score is required")
        @Min(value = 300, message = "CIBIL score must be at least 300")
        @Max(value = 900, message = "CIBIL score cannot exceed 900")
        Integer cibilScore,

        @NotNull(message = "Loan tenure is required")
        @Positive(message = "Loan tenure must be positive")
        @Max(value = 480, message = "Loan tenure cannot exceed 480 months")
        Integer tenureInMonths,

        @NotNull(message = "Employment type is required")
        EmploymentType employmentType,

        @NotNull(message = "Loan type is required")
        LoanType loanType

) {
}
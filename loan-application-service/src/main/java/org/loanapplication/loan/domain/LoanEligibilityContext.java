package org.loanapplication.loan.domain;

import org.loanapplication.loan.entity.LoanApplicationEntity;

import java.time.LocalDate;

public record LoanEligibilityContext(

        LoanApplicationEntity loan,

        LocalDate dateOfBirth

) {
}
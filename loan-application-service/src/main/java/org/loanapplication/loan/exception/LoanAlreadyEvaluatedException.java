package org.loanapplication.loan.exception;

import org.loanapplication.loan.enums.LoanStatus;

public class LoanAlreadyEvaluatedException extends RuntimeException {

    public LoanAlreadyEvaluatedException(LoanStatus status) {

        super("Loan application has already been evaluated. "
                + "Current status: " + status);
    }
}
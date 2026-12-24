package org.loanapplication.loan.exception;

public class InvalidRejectionReasonException extends RuntimeException {

    public InvalidRejectionReasonException() {

        super("A valid rejection reason is required");
    }
}
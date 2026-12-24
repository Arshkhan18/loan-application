package org.loanapplication.loan.exception;

import jakarta.servlet.http.HttpServletRequest;

import org.loanapplication.common.dto.ErrorResponse;
import org.loanapplication.common.exception.ErrorResponseFactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class LoanExceptionHandler {

    private static final Logger log =
            LoggerFactory.getLogger(LoanExceptionHandler.class);

    @ExceptionHandler(LoanNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleLoanNotFound(
            LoanNotFoundException ex,
            HttpServletRequest request) {

        return ErrorResponseFactory.build(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request.getRequestURI()
        );
    }

    @ExceptionHandler(LoanAlreadyEvaluatedException.class)
    public ResponseEntity<ErrorResponse> handleLoanAlreadyEvaluated(
            LoanAlreadyEvaluatedException ex,
            HttpServletRequest request) {

        return ErrorResponseFactory.build(
                HttpStatus.CONFLICT,
                ex.getMessage(),
                request.getRequestURI()
        );
    }

    @ExceptionHandler(InvalidRejectionReasonException.class)
    public ResponseEntity<ErrorResponse> handleInvalidRejectionReason(
            InvalidRejectionReasonException ex,
            HttpServletRequest request) {

        log.error("Invalid rejection reason during loan evaluation", ex);

        return ErrorResponseFactory.build(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Unable to complete loan evaluation",
                request.getRequestURI()
        );
    }
}
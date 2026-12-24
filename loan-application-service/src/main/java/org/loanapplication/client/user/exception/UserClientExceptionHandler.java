package org.loanapplication.client.user.exception;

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
public class UserClientExceptionHandler {

    private static final Logger log =
            LoggerFactory.getLogger(UserClientExceptionHandler.class);

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleUserNotFound(
            UserNotFoundException ex,
            HttpServletRequest request) {

        return ErrorResponseFactory.build(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request.getRequestURI()
        );
    }

    @ExceptionHandler(UserServiceUnavailableException.class)
    public ResponseEntity<ErrorResponse> handleServiceUnavailable(
            UserServiceUnavailableException ex,
            HttpServletRequest request) {

        log.error("User Service is unavailable", ex);

        return ErrorResponseFactory.build(
                HttpStatus.SERVICE_UNAVAILABLE,
                ex.getMessage(),
                request.getRequestURI()
        );
    }

    @ExceptionHandler(UserServiceTimeoutException.class)
    public ResponseEntity<ErrorResponse> handleServiceTimeout(
            UserServiceTimeoutException ex,
            HttpServletRequest request) {

        log.error("User Service request timed out", ex);

        return ErrorResponseFactory.build(
                HttpStatus.GATEWAY_TIMEOUT,
                ex.getMessage(),
                request.getRequestURI()
        );
    }

    @ExceptionHandler(InvalidUserServiceResponseException.class)
    public ResponseEntity<ErrorResponse> handleInvalidResponse(
            InvalidUserServiceResponseException ex,
            HttpServletRequest request) {

        log.error("Invalid response from User Service", ex);

        return ErrorResponseFactory.build(
                HttpStatus.BAD_GATEWAY,
                ex.getMessage(),
                request.getRequestURI()
        );
    }
}
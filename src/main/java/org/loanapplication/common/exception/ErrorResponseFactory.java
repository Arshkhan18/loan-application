package org.loanapplication.common.exception;

import org.loanapplication.common.dto.ErrorResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

public final class ErrorResponseFactory {

    private ErrorResponseFactory() {
    }

    public static ResponseEntity<ErrorResponse> build(
            HttpStatus status,
            String message,
            String path) {

        ErrorResponse response = new ErrorResponse(
                status.value(),
                status.getReasonPhrase(),
                message,
                path,
                LocalDateTime.now()
        );

        return ResponseEntity.status(status).body(response);
    }
}
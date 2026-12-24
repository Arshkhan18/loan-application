package org.loanapplication.common.dto;

import java.time.LocalDateTime;
import java.util.Map;

public record ValidationErrorResponse(

        int status,
        String error,
        String message,
        String path,
        LocalDateTime timestamp,
        Map<String, String> fieldErrors

) {
}
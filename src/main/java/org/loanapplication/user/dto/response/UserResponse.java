package org.loanapplication.user.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String name,
        String email,
        LocalDate dateOfBirth,
        String address,
        LocalDateTime createdAt
) {
}
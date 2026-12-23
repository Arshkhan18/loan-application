package org.loanapplication.dto.request;

import java.time.LocalDate;

public record CreateUserRequest(
        String name,
        String email,
        LocalDate dateOfBirth,
        String address
) {
}
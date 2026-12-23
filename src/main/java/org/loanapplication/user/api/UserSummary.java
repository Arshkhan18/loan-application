package org.loanapplication.user.api;

import java.time.LocalDate;

public record UserSummary(
        Long id,
        LocalDate dateOfBirth
) {
}
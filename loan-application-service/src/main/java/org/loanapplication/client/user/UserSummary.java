package org.loanapplication.client.user;

import java.time.LocalDate;

public record UserSummary(
        Long id,
        LocalDate dateOfBirth
) {
}
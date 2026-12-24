package org.loanapplication.loan.domain.rule;

import org.loanapplication.loan.domain.LoanEligibilityContext;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.Period;
import java.util.Optional;

@Component
@Order(1)
public class AgeEligibilityRule implements LoanEligibilityRule {

    private static final int MINIMUM_AGE = 21;
    private static final int MAXIMUM_AGE = 60;

    @Override
    public Optional<String> validate(LoanEligibilityContext context) {

        LocalDate dateOfBirth = context.dateOfBirth();

        int age = Period.between(
                dateOfBirth,
                LocalDate.now()
        ).getYears();

        if (age < MINIMUM_AGE || age > MAXIMUM_AGE) {

            return Optional.of(
                    "Age must be between "
                            + MINIMUM_AGE
                            + " and "
                            + MAXIMUM_AGE
                            + " years"
            );
        }

        return Optional.empty();
    }
}
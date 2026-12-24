package org.loanapplication.loan.domain.rule;

import org.loanapplication.loan.domain.LoanEligibilityContext;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Order(3)
public class CreditScoreRule implements LoanEligibilityRule {

    private static final int MINIMUM_CREDIT_SCORE = 700;

    @Override
    public Optional<String> validate(LoanEligibilityContext context) {

        int creditScore = context.loan().getCibilScore();

        if (creditScore < MINIMUM_CREDIT_SCORE) {

            return Optional.of(
                    "Credit score must be at least "
                            + MINIMUM_CREDIT_SCORE
            );
        }

        return Optional.empty();
    }
}
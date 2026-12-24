package org.loanapplication.loan.domain.rule;

import org.loanapplication.loan.domain.LoanEligibilityContext;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

@Component
@Order(2)
public class IncomeEligibilityRule implements LoanEligibilityRule {

    private static final BigDecimal MINIMUM_MONTHLY_INCOME =
            new BigDecimal("25000");

    @Override
    public Optional<String> validate(LoanEligibilityContext context) {

        BigDecimal monthlyIncome =
                context.loan().getMonthlyIncome();

        if (monthlyIncome.compareTo(MINIMUM_MONTHLY_INCOME) < 0) {

            return Optional.of(
                    "Monthly income must be at least Rs. "
                            + MINIMUM_MONTHLY_INCOME
            );
        }

        return Optional.empty();
    }
}
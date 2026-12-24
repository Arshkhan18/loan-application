package org.loanapplication.loan.domain.rule;

import org.loanapplication.loan.domain.LoanEligibilityContext;
import org.loanapplication.loan.domain.calculator.EmiCalculator;
import org.loanapplication.loan.entity.LoanApplicationEntity;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

@Component
@Order(4)
public class EmiEligibilityRule implements LoanEligibilityRule {

    private static final BigDecimal ANNUAL_INTEREST_RATE =
            new BigDecimal("12");

    private static final BigDecimal MAXIMUM_EMI_RATIO =
            new BigDecimal("0.50");

    private final EmiCalculator emiCalculator;

    public EmiEligibilityRule(EmiCalculator emiCalculator) {
        this.emiCalculator = emiCalculator;
    }

    @Override
    public Optional<String> validate(LoanEligibilityContext context) {

        LoanApplicationEntity loan = context.loan();

        BigDecimal proposedEmi = emiCalculator.calculate(
                loan.getLoanAmount(),
                ANNUAL_INTEREST_RATE,
                loan.getTenureInMonths()
        );

        BigDecimal totalEmi = loan.getExistingMonthlyEmi()
                .add(proposedEmi);

        BigDecimal maximumAllowedEmi = loan.getMonthlyIncome()
                .multiply(MAXIMUM_EMI_RATIO);

        if (totalEmi.compareTo(maximumAllowedEmi) > 0) {

            return Optional.of(
                    "Total monthly EMI exceeds 50% of monthly income"
            );
        }

        return Optional.empty();
    }
}
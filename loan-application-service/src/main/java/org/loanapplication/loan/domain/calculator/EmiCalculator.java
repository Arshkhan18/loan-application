package org.loanapplication.loan.domain.calculator;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

@Component
public class EmiCalculator {

    private static final BigDecimal MONTHLY_RATE_DIVISOR =
            new BigDecimal("1200");

    private static final MathContext MATH_CONTEXT =
            MathContext.DECIMAL128;

    public BigDecimal calculate(
            BigDecimal principal,
            BigDecimal annualInterestRate,
            int tenureInMonths) {

        if (principal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Principal must be greater than zero"
            );
        }

        if (annualInterestRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Interest rate cannot be negative"
            );
        }

        if (tenureInMonths <= 0) {
            throw new IllegalArgumentException(
                    "Tenure must be greater than zero"
            );
        }

        if (annualInterestRate.compareTo(BigDecimal.ZERO) == 0) {

            return principal.divide(
                    BigDecimal.valueOf(tenureInMonths),
                    2,
                    RoundingMode.HALF_UP
            );
        }

        BigDecimal monthlyRate = annualInterestRate.divide(
                MONTHLY_RATE_DIVISOR,
                MATH_CONTEXT
        );

        BigDecimal power = BigDecimal.ONE
                .add(monthlyRate)
                .pow(tenureInMonths, MATH_CONTEXT);

        BigDecimal numerator = principal
                .multiply(monthlyRate)
                .multiply(power);

        BigDecimal denominator = power.subtract(BigDecimal.ONE);

        return numerator.divide(
                denominator,
                2,
                RoundingMode.HALF_UP
        );
    }
}
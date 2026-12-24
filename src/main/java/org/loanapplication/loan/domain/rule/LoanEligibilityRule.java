package org.loanapplication.loan.domain.rule;

import org.loanapplication.loan.domain.LoanEligibilityContext;

import java.util.Optional;

public interface LoanEligibilityRule {

    Optional<String> validate(LoanEligibilityContext context);

}
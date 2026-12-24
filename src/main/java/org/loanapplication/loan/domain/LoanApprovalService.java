package org.loanapplication.loan.domain;

import org.loanapplication.loan.domain.rule.LoanEligibilityRule;
import org.loanapplication.loan.entity.LoanApplicationEntity;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoanApprovalService {

    private final List<LoanEligibilityRule> rules;

    public LoanApprovalService(List<LoanEligibilityRule> rules) {

        if (rules.isEmpty()) {
            throw new IllegalStateException(
                    "At least one eligibility rule is required"
            );
        }

        this.rules = List.copyOf(rules);
    }

    public void evaluate(LoanEligibilityContext context) {

        LoanApplicationEntity loan = context.loan();

        for (LoanEligibilityRule rule : rules) {

            Optional<String> rejectionReason =
                    rule.validate(context);

            if (rejectionReason.isPresent()) {

                loan.reject(rejectionReason.get());

                return;
            }
        }

        loan.approve();
    }
}
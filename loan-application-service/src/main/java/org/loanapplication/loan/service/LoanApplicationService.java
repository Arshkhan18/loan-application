package org.loanapplication.loan.service;

import org.loanapplication.client.user.UserLookup;
import org.loanapplication.client.user.UserSummary;

import org.loanapplication.loan.domain.LoanApprovalService;
import org.loanapplication.loan.domain.LoanEligibilityContext;
import org.loanapplication.loan.dto.request.CreateLoanRequest;
import org.loanapplication.loan.dto.response.LoanResponse;
import org.loanapplication.loan.entity.LoanApplicationEntity;
import org.loanapplication.loan.exception.LoanNotFoundException;
import org.loanapplication.loan.mapper.LoanMapper;
import org.loanapplication.loan.repository.LoanApplicationRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LoanApplicationService {

    private final LoanApplicationRepository loanApplicationRepository;
    private final LoanApprovalService loanApprovalService;
    private final LoanMapper loanMapper;
    private final UserLookup userLookup;

    public LoanApplicationService(
            LoanApplicationRepository loanApplicationRepository,
            LoanApprovalService loanApprovalService,
            LoanMapper loanMapper,
            UserLookup userLookup) {

        this.loanApplicationRepository = loanApplicationRepository;
        this.loanApprovalService = loanApprovalService;
        this.loanMapper = loanMapper;
        this.userLookup = userLookup;
    }

    public LoanResponse applyForLoan(CreateLoanRequest request) {

        UserSummary user =
                userLookup.getUserById(request.userId());

        LoanApplicationEntity loan =
                loanMapper.toEntity(request);

        LoanEligibilityContext context =
                new LoanEligibilityContext(
                        loan,
                        user.dateOfBirth()
                );

        loanApprovalService.evaluate(context);

        LoanApplicationEntity savedLoan =
                loanApplicationRepository.save(loan);

        return loanMapper.toResponse(savedLoan);
    }

    @Transactional(readOnly = true)
    public LoanResponse getLoanById(Long id) {

        LoanApplicationEntity loan = loanApplicationRepository
                .findById(id)
                .orElseThrow(() -> new LoanNotFoundException(id));

        return loanMapper.toResponse(loan);
    }

    public List<LoanResponse> getLoansByUserId(Long userId) {

        userLookup.getUserById(userId);

        return loanApplicationRepository.findByUserId(userId)
                .stream()
                .map(loanMapper::toResponse)
                .toList();
    }
}
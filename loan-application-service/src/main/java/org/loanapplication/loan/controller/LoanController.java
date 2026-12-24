package org.loanapplication.loan.controller;

import jakarta.validation.Valid;

import org.loanapplication.loan.dto.request.CreateLoanRequest;
import org.loanapplication.loan.dto.response.LoanResponse;
import org.loanapplication.loan.service.LoanApplicationService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanApplicationService loanApplicationService;

    public LoanController(
            LoanApplicationService loanApplicationService) {

        this.loanApplicationService = loanApplicationService;
    }

    @PostMapping
    public ResponseEntity<LoanResponse> applyForLoan(
            @Valid @RequestBody CreateLoanRequest request) {

        LoanResponse response =
                loanApplicationService.applyForLoan(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanResponse> getLoanById(
            @PathVariable("id") Long id) {

        LoanResponse response =
                loanApplicationService.getLoanById(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<LoanResponse>> getLoansByUserId(
            @PathVariable("userId") Long userId) {

        List<LoanResponse> responses =
                loanApplicationService.getLoansByUserId(userId);

        return ResponseEntity.ok(responses);
    }
}
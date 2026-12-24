package org.loanapplication.loan.entity;

import jakarta.persistence.*;

import org.loanapplication.loan.enums.EmploymentType;
import org.loanapplication.loan.enums.LoanStatus;
import org.loanapplication.loan.enums.LoanType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.loanapplication.loan.exception.LoanAlreadyEvaluatedException;
import org.loanapplication.loan.exception.InvalidRejectionReasonException;

@Entity
@Table(name = "loan_applications")
public class LoanApplicationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "loan_amount", nullable = false,
            precision = 15, scale = 2)
    private BigDecimal loanAmount;

    @Column(name = "monthly_income", nullable = false,
            precision = 15, scale = 2)
    private BigDecimal monthlyIncome;

    @Column(name = "existing_monthly_emi", nullable = false,
            precision = 15, scale = 2)
    private BigDecimal existingMonthlyEmi;

    @Column(name = "cibil_score", nullable = false)
    private Integer cibilScore;

    @Column(name = "tenure_in_months", nullable = false)
    private Integer tenureInMonths;

    @Enumerated(EnumType.STRING)
    @Column(name = "employment_type", nullable = false)
    private EmploymentType employmentType;

    @Enumerated(EnumType.STRING)
    @Column(name = "loan_type", nullable = false)
    private LoanType loanType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanStatus status;

    @Column(name = "rejection_reason", length = 500)
    private String rejectionReason;

    @Column(name = "applied_at", nullable = false,
            updatable = false)
    private LocalDateTime appliedAt;

    protected LoanApplicationEntity() {
    }

    public LoanApplicationEntity(
            Long userId,
            BigDecimal loanAmount,
            BigDecimal monthlyIncome,
            BigDecimal existingMonthlyEmi,
            Integer cibilScore,
            Integer tenureInMonths,
            EmploymentType employmentType,
            LoanType loanType) {

        this.userId = userId;
        this.loanAmount = loanAmount;
        this.monthlyIncome = monthlyIncome;
        this.existingMonthlyEmi = existingMonthlyEmi;
        this.cibilScore = cibilScore;
        this.tenureInMonths = tenureInMonths;
        this.employmentType = employmentType;
        this.loanType = loanType;
        this.status = LoanStatus.PENDING;
    }

    @PrePersist
    private void onCreate() {
        this.appliedAt = LocalDateTime.now();
    }

    public void approve() {

        ensurePending();

        this.status = LoanStatus.APPROVED;
        this.rejectionReason = null;
    }

    public void reject(String reason) {

        ensurePending();

        if (reason == null || reason.isBlank()) {
            throw new InvalidRejectionReasonException();
        }

        this.status = LoanStatus.REJECTED;
        this.rejectionReason = reason;
    }

    private void ensurePending() {

        if (this.status != LoanStatus.PENDING) {
            throw new LoanAlreadyEvaluatedException(this.status);
        }
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public BigDecimal getLoanAmount() {
        return loanAmount;
    }

    public BigDecimal getMonthlyIncome() {
        return monthlyIncome;
    }

    public BigDecimal getExistingMonthlyEmi() {
        return existingMonthlyEmi;
    }

    public Integer getCibilScore() {
        return cibilScore;
    }

    public Integer getTenureInMonths() {
        return tenureInMonths;
    }

    public EmploymentType getEmploymentType() {
        return employmentType;
    }

    public LoanType getLoanType() {
        return loanType;
    }

    public LoanStatus getStatus() {
        return status;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public LocalDateTime getAppliedAt() {
        return appliedAt;
    }
}
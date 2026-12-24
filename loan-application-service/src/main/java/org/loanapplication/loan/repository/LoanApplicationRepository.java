package org.loanapplication.loan.repository;

import org.loanapplication.loan.entity.LoanApplicationEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface LoanApplicationRepository
        extends JpaRepository<LoanApplicationEntity, Long> {

    @Transactional(readOnly = true)
    List<LoanApplicationEntity> findByUserId(Long userId);
}
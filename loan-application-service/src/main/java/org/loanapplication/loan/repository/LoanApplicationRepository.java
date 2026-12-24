package org.loanapplication.loan.repository;

import org.loanapplication.loan.entity.LoanApplicationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanApplicationRepository
        extends JpaRepository<LoanApplicationEntity, Long> {

    List<LoanApplicationEntity> findByUserId(Long userId);

}
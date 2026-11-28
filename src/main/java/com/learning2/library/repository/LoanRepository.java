package com.learning2.library.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learning2.library.entity.Loan;

public interface LoanRepository extends JpaRepository<Loan, Integer> {

    List<Loan> findByReturnedTrue();

    List<Loan> findByMember_Id(int member_id);

    List<Loan> findByReturnedFalseAndExpireDateLessThan(LocalDate date);

    List<Loan> findByReturnedFalseAndExpireDateLessThanAndOverdueCountedFalse(LocalDate date);
}

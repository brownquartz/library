package com.learning2.library.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learning2.library.entity.Loan;
import com.learning2.library.enums.LoanDuration;
import com.learning2.library.service.AuthService;
import com.learning2.library.service.LoanService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@RestController 
@RequestMapping ("/loan")
public class LoanController {
    private LoanService los;
    private AuthService aus;

    public LoanController(LoanService los, AuthService aus) {
        this.los = los;
        this.aus = aus;
    }

    // addLoan에서 현재 librarian
    @PostMapping
    public void addLoan(@RequestBody Loan loan) {
        int memberId = aus.isLibrarianLogin() ?
            loan.getMember().getId():
            aus.getCurrentMemberId();
        
        los.addLoan(loan.getBookInventory().getId(), memberId, loan.getStartDate(), loan.getExpireDate());
    }

    @GetMapping("/{id}")
    public Loan getLoanById(@PathVariable int id) {
        aus.validateOwner(los.getLoanById(id).getMember().getId());
        return los.getLoanById(id);
    }

    @GetMapping
    public List<Loan> getAllLoan() {
        return los.getAllLoan();
    }

    @GetMapping("/overdue")
    public List<Loan> getOverdueLoans() {
        return los.getOverdueLoans(LocalDate.now());    
    }
    
    // 멤버용, 사서용 나눠서 하기
    @PutMapping("/{id}")
    public void modifyLoanById(@PathVariable int id, @RequestBody Loan loan) {
        los.modifyLoanById(id, loan);
    }

    // 지우지말고 비활성화하기
    @DeleteMapping("/{id}")
    public void deleteLoanById(@PathVariable int id) {
        aus.validateOwner(los.getLoanById(id).getMember().getId());
        los.deleteLoanById(id);
    }

    // 멤버용, 사서용 나눠서 하기
    @PutMapping("/{id}/renewal")
    public void renewalLoanById(@PathVariable int id, @RequestBody LoanDuration loanDuration) {
        aus.validateOwner(los.getLoanById(id).getMember().getId());
        los.renewalLoan(id, loanDuration);
    }

    // 멤버용, 사서용 나눠서 하기
    @PutMapping("/{id}/return")
    public void returnCopiesById(@PathVariable int id, @RequestBody int count) {
        aus.validateOwner(los.getLoanById(id).getMember().getId());
        los.returnCopiesById(id, count);
    }

}

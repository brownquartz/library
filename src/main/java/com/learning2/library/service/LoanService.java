package com.learning2.library.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.learning2.library.dto.ModifyBookInventoryRequest;
import com.learning2.library.entity.BookInventory;
import com.learning2.library.entity.Loan;
import com.learning2.library.entity.Member;
import com.learning2.library.enums.LoanDuration;
import com.learning2.library.exception.BadRequestException;
import com.learning2.library.exception.ForbiddenException;
import com.learning2.library.exception.NotFoundException;
import com.learning2.library.repository.LoanRepository;

import jakarta.transaction.Transactional;

@Service 
public class LoanService {
    private LoanRepository lop;
    private BookInventoryService bis;
    private MemberService mes;

    private int LOAN_MAX_RENEWALDURATION = 30;

    public LoanService(LoanRepository lop, BookInventoryService bis, MemberService mes) {
        this.lop = lop;
        this.bis = bis;
        this.mes = mes;
    }

    public void addLoan(int bookInventoryId, int memberId, LocalDate loanStartDate, LocalDate loanExpireDate) {
        Member member = mes.getMemberById(memberId);
        if (member == null)
            throw new NotFoundException("member is not exist");
        BookInventory bi = bis.getBookInventoryById(bookInventoryId);
        if (bi.getTotalCopies() == 0) 
            throw new BadRequestException("全体巻数がありません。");
        if (bi.getAvailableCopies() == 0) 
            throw new BadRequestException("利用可能巻数がありません。");

        // Member 保存
        mes.addLoanCount(member.getId());

        // BookInventory 保存
        bi.setAvailableCopies(bi.getAvailableCopies() - 1);
        bis.modifyBookInventoryById(bi.getId(), new ModifyBookInventoryRequest(bi.getTotalCopies(), bi.getAvailableCopies()));
        
        // Loan 保存
        Loan loan = new Loan();
        loan.setBookInventory(bi);
        loan.setStartDate(loanStartDate);
        loan.setExpireDate(loanExpireDate);
        loan.setMember(member);
        loan.setRenewalDuration(0);
        loan.setReturned(false);
        loan.setOverdueCounted(false);

        lop.save(loan);
    }

    public Loan getLoanById(int id) {
        return lop.findById(id).orElseThrow(() -> new NotFoundException("not exist id"));
    }

    public List<Loan> getAllLoan() {
        return lop.findAll();
    }

    public List<Loan> getOverdueLoans(LocalDate today) {
        return lop.findByReturnedFalseAndExpireDateLessThan(today);
    }

    public List<Loan> getNewlyOverdueLoans(LocalDate today) {
        return lop.findByReturnedFalseAndExpireDateLessThanAndOverdueCountedFalse(today);
    }

    public List<Loan> getLoansByMemberId(int member_id) {
        return lop.findByMember_Id(member_id);
    }

    public void modifyLoanById(int id, Loan loan) {
        Loan before = getLoanById(id);
        if (loan.getExpireDate() != null)
            before.setExpireDate(loan.getExpireDate());
        if (loan.getReturnedDate() != null)
            before.setReturnedDate(loan.getReturnedDate());
        if (loan.getStartDate() != null)
            before.setStartDate(loan.getStartDate());
        if (loan.isReturned() != null)
            before.setReturned(loan.isReturned());
        if (loan.getRenewalDuration() != null)
            before.setRenewalDuration(loan.getRenewalDuration());
        lop.save(before);
    }

    public void setOverdueCounted(int id) {
        Loan loan = getLoanById(id);
        loan.setOverdueCounted(true);
        lop.save(loan);
    }

    public void deleteLoanById(int id) {
        lop.deleteById(id);
    }

    @Transactional 
    public void returnCopiesById(int id, int count) {
        Loan loan = getLoanById(id);
        if (loan.getBookInventory() == null)
            throw new NotFoundException("BookInventory情報がありません。");
        BookInventory bi = bis.getBookInventoryById(loan.getBookInventory().getId());
        bis.modifyBookInventoryById(bi.getId(), new ModifyBookInventoryRequest(bi.getTotalCopies(), bi.getAvailableCopies() + count));
        loan.setReturned(true);
        loan.setReturnedDate(LocalDate.now());
        lop.save(loan);
    }
    
    public void renewalLoan(int id, LoanDuration loanDate) {
        Loan loan = getLoanById(id);
        if (loan.getRenewalDuration() + loanDate.getDay() > LOAN_MAX_RENEWALDURATION)
            throw new ForbiddenException("最大貸与日数を超えます。");
        if (loan.getMember() == null)
            throw new NotFoundException("借りるユーザーが指定されていません。");
        loan.setRenewalDuration(loan.getRenewalDuration() + loanDate.getDay());
        loan.setExpireDate(loan.getExpireDate().plusDays(loanDate.getDay()));
        Member member = mes.getMemberById(loan.getMember().getId());
        mes.addRenewalCount(member.getId());
        lop.save(loan);
    }
}

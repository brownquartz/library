package com.learning2.library.config;

import java.time.LocalDate;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.learning2.library.entity.Loan;
import com.learning2.library.service.LoanService;
import com.learning2.library.service.MemberService;

@Component 
public class OverdueLoanScheduler {
    LoanService los;
    MemberService mes;

    public OverdueLoanScheduler(LoanService los, MemberService mes) {
        this.los = los;
        this.mes = mes;
    }

    // @Scheduled(cron = "0 0 0 * * *")
    @Scheduled(fixedRate = 10000)
    public void checkOverdueLoans() {
        List<Loan> newlyOverdue = los.getNewlyOverdueLoans(LocalDate.now());
        for (Loan loan : newlyOverdue) {
            mes.addOverdueCount(loan.getMember().getId());
            los.setOverdueCounted(loan.getId());
        }
    }

}

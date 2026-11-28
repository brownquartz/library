package com.learning2.library.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.learning2.library.entity.Librarian;
import com.learning2.library.entity.Member;
import com.learning2.library.entity.MemberAccount;
import com.learning2.library.exception.ForbiddenException;

@Service
public class AuthService {
    private MemberAccountService mas;
    private LibrarianService lis;

    public AuthService(MemberAccountService mas, LibrarianService lis) {
        this.mas = mas;
        this.lis = lis;
    }

    public MemberAccount getCurrentMemberAccount() {
        String accountName = SecurityContextHolder.getContext().getAuthentication().getName();
        return mas.getMemberAccountByAccountName(accountName);
    }

    public Member getCurrentMember() {
        return getCurrentMemberAccount().getMember();
    }

    public int getCurrentMemberId() {
        return getCurrentMember().getId();
    }

    public Librarian getCurrentLibrarian() {
        String accountName = SecurityContextHolder.getContext().getAuthentication().getName();
        return lis.getLibrarianByAccountName(accountName);
    }

    public int getCurrentLibrarianId() {
        return getCurrentLibrarian().getId();
    }

    public boolean isLibrarianLogin() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("LIBRARIAN"));
    }

    public void validateOwner(int memberId) {
        if (isLibrarianLogin() || getCurrentMemberId() == memberId)
            return;
        throw new ForbiddenException("not yours");
    }
}

package com.learning2.library.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.learning2.library.entity.MemberAccount;
import com.learning2.library.exception.BadRequestException;
import com.learning2.library.exception.NotFoundException;
import com.learning2.library.repository.MemberAccountRepository;

@Service 
public class MemberAccountService {
    private MemberAccountRepository mar;
    private PasswordEncoder pe;

    public MemberAccountService(MemberAccountRepository mar, PasswordEncoder pe) {
        this.mar = mar;
        this.pe = pe;
    }

    public void addMemberAccount(MemberAccount memberAccount) {
        memberAccount.setPassword(pe.encode(memberAccount.getPassword()));
        mar.save(memberAccount);
    }

    public MemberAccount getMemberAccountById(int id) {
        return mar.findById(id).orElseThrow(() -> new NotFoundException("not found"));
    }

    public List<MemberAccount> getAllMemberAccounts() {
        return mar.findAll();
    }

    public MemberAccount getMemberAccountByAccountName(String accountName) {
        return mar.findByAccountName(accountName).orElseThrow(() -> new NotFoundException("not found"));
    }

    public void modifyMemberAccountById(int id, MemberAccount memberAccount, int tokenId) {
        MemberAccount before = getMemberAccountById(id);
        if (id != tokenId)
            throw new BadRequestException("not your account");
        if (memberAccount.getPassword() != null) 
            before.setPassword(pe.encode(memberAccount.getPassword()));
        mar.save(before);
    }

    public void deleteMemberAccountById(int id) {
        mar.deleteById(id);
    }
    
}

package com.learning2.library.controller;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learning2.library.config.JwtUtil;
import com.learning2.library.entity.MemberAccount;
import com.learning2.library.exception.BadRequestException;
import com.learning2.library.service.AuthService;
import com.learning2.library.service.MemberAccountService;

@RestController 
@RequestMapping("/memberAccount")
public class MemberAccountController {
    private MemberAccountService mas;
    private PasswordEncoder pe;
    private JwtUtil ju;
    private AuthService aus;

    public MemberAccountController(MemberAccountService mas, PasswordEncoder pe, JwtUtil ju, AuthService aus) {
        this.mas = mas;
        this.pe = pe;
        this.ju = ju;
        this.aus = aus;
    }

    @PostMapping 
    public void addMemberAccount(@RequestBody MemberAccount memberAccount) {
        mas.addMemberAccount(memberAccount);
    }

    @GetMapping("/{id}")
    public MemberAccount getMemberAccountById(@PathVariable int id) {
        aus.validateOwner(mas.getMemberAccountById(id).getMember().getId());
        return mas.getMemberAccountById(id);
    }

    @GetMapping 
    public List<MemberAccount> getAllMemberAccounts() {
        return mas.getAllMemberAccounts();
    }

    @PutMapping("/{id}")
    public void modifyMemberAccountById(@PathVariable int id, @RequestBody MemberAccount memberAccount) {
        aus.validateOwner(mas.getMemberAccountById(id).getMember().getId());
        mas.modifyMemberAccountById(id, memberAccount, aus.getCurrentMemberAccount().getId());
    }

    @DeleteMapping("/{id}")
    public void deleteMemberAccountById(@PathVariable int id) {
        
        aus.validateOwner(mas.getMemberAccountById(id).getMember().getId());
        mas.deleteMemberAccountById(id);
        
    }

    @PostMapping("/login")
    public String loginMemberAccount(@RequestBody MemberAccount memberAccount) {
        MemberAccount candidate = mas.getMemberAccountByAccountName(memberAccount.getAccountName());
        if (pe.matches(memberAccount.getPassword(), candidate.getPassword())) {
            return ju.GenerateMemberToken(memberAccount.getAccountName());
        }
        throw new BadRequestException("wrong password");
    }
    
}

package com.learning2.library.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learning2.library.dto.ModifyMemberRequest;
import com.learning2.library.entity.Loan;
import com.learning2.library.entity.Member;
import com.learning2.library.service.AuthService;
import com.learning2.library.service.LoanService;
import com.learning2.library.service.MemberService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@RestController 
@RequestMapping("/member")
public class MemberController {
    private MemberService mbs;
    private LoanService los;
    private AuthService aus;

    public MemberController(MemberService mbs, LoanService los, AuthService aus) {
        this.mbs = mbs;
        this.los = los;
        this.aus = aus;
    }

    @PostMapping
    public void addMember(@RequestBody Member member) {
        mbs.addMember(member);
    }

    @GetMapping("/{id}")
    public Member getMemberById(@PathVariable int id) {
        aus.validateOwner(id);
        return mbs.getMemberById(id);        
    }

    @GetMapping
    public List<Member> getAllMembers() {
        return mbs.getAllMember();
    }

    @PutMapping("/{id}")
    public void modifyMemberById(@PathVariable int id, @RequestBody ModifyMemberRequest request) {
        aus.validateOwner(id);
        mbs.modifyMemberById(id, request);
    }
    
    @DeleteMapping("/{id}")
    public void deleteMemberById(@PathVariable int id) {
        aus.validateOwner(id);
        mbs.deleteMemberById(id);
    }

    @GetMapping("/{id}/loan")
    public List<Loan> getLoansByid(@PathVariable int id) {
        aus.validateOwner(id);
        return los.getLoansByMemberId(id);
    }
    
}

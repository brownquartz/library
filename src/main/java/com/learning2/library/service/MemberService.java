package com.learning2.library.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.learning2.library.dto.ModifyMemberRequest;
import com.learning2.library.entity.Member;
import com.learning2.library.exception.NotFoundException;
import com.learning2.library.repository.MemberRepository;

@Service 
public class MemberService {
    private MemberRepository mbr;

    public MemberService(MemberRepository mbr) {
        this.mbr = mbr;
    }

    public void addMember(Member member) {
        member.setCreateDate(LocalDate.now());
        member.setLoanCount(0);
        member.setOverdueCount(0);
        member.setRenewalCount(0);
        mbr.save(member);
    }

    public Member getMemberById(int id) {
        return mbr.findById(id).orElseThrow(() -> new NotFoundException("not valid id"));
    }

    public List<Member> getAllMember() {
        return mbr.findAll();
    }

    public void modifyMemberById(int id, ModifyMemberRequest request) {
        Member before = getMemberById(id);
        if (request.getBirthDate() != null)
            before.setBirthDate(request.getBirthDate());
        if (request.getName() != null)
            before.setName(request.getName());
        mbr.save(before);
    }

    public void deleteMemberById(int id) {
        mbr.deleteById(id);
    }

    public void addLoanCount(int id) {
        Member member = getMemberById(id);
        member.setLoanCount(member.getLoanCount() + 1);
        mbr.save(member);
    }

    public void addRenewalCount(int id) {
        Member member = getMemberById(id);
        member.setRenewalCount(member.getRenewalCount() + 1);
        mbr.save(member);
    }

    public void addOverdueCount(int id) {
        Member member = getMemberById(id);
        member.setOverdueCount(member.getOverdueCount() + 1);
        mbr.save(member);
    }
    
}

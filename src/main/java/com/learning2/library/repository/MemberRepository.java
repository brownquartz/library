package com.learning2.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learning2.library.entity.Member;

public interface MemberRepository extends JpaRepository<Member, Integer> {

}

package com.learning2.library.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learning2.library.entity.MemberAccount;

public interface MemberAccountRepository extends JpaRepository<MemberAccount, Integer> {

    Optional<MemberAccount> findByAccountName(String accountName);

}

package com.learning2.library.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learning2.library.entity.Librarian;

public interface LibrarianRepository extends JpaRepository<Librarian, Integer> {

    Optional<Librarian> findByAccountName(String accountName);

}

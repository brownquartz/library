package com.learning2.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learning2.library.entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer> {

}

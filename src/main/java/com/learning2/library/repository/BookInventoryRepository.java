package com.learning2.library.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learning2.library.entity.BookInventory;

public interface BookInventoryRepository extends JpaRepository<BookInventory, Integer> {

    List<BookInventory> findByBook_TitleContaining(String bookTitle);

    List<BookInventory> findByBook_AuthorContaining(String author);

    List<BookInventory> findByBook_TranslatorContaining(String translator);

    List<BookInventory> findByBook_CategoryContaining(String category);

    List<BookInventory> findByBook_GenreContaining(String genre);
}

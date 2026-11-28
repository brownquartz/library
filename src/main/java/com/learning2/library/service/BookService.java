package com.learning2.library.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.learning2.library.entity.Book;
import com.learning2.library.exception.NotFoundException;
import com.learning2.library.repository.BookRepository;

@Service 
public class BookService {
    BookRepository bor;

    public BookService(BookRepository bor) {
        this.bor = bor;
    }

    public void addBook(Book book) {
        bor.save(book);
    }

    public Book getBookById(int id) {
        return bor.findById(id).orElseThrow(() -> new NotFoundException("not exist id"));
    }

    // public List<Book> getAllBook() {
    //     return bor.findAll();
    // }

    public Page<Book> getAllBook(Pageable pageable) {
        return bor.findAll(pageable);
    }

    public void modifyBookById(int id, Book book) {
        Book before = getBookById(id);
        if (book.getAuthor() != null)
            before.setAuthor(book.getAuthor());
        if (book.getCategory() != null)
            before.setCategory(book.getCategory());
        if (book.getGenre() != null)
            before.setGenre(book.getGenre());
        if (book.getPublishedYear() != null)
            before.setPublishedYear(book.getPublishedYear());
        if (book.getTitle() != null) 
            before.setTitle(book.getTitle());
        if (book.getTranslator() != null)
            before.setTranslator(book.getTranslator());

        bor.save(before);
    }

    public void deleteBookById(int id) {
        Book book = getBookById(id);
        bor.delete(book);
    }

}

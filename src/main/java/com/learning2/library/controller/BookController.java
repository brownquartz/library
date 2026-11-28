package com.learning2.library.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learning2.library.entity.Book;
import com.learning2.library.service.BookService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@RestController 
@RequestMapping ("/book")
public class BookController {
    private BookService bos;

    public BookController(BookService bos) {
        this.bos = bos;
    }
    
    @PostMapping
    public void addBook(@RequestBody Book book) {
        bos.addBook(book);
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {
        return bos.getBookById(id);
    }

    @GetMapping
    public Page<Book> getAllBooks(Pageable pageable) {
        return bos.getAllBook(pageable);
    }

    @PutMapping("/{id}")
    public void modifyBookById(@PathVariable int id, @RequestBody Book book) {
        bos.modifyBookById(id, book);
    }
    
    @DeleteMapping("/{id}")
    public void deleteBookById(@PathVariable int id) {
        bos.deleteBookById(id);
    }
}

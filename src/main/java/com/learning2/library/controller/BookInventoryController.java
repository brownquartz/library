package com.learning2.library.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learning2.library.dto.ModifyBookInventoryRequest;
import com.learning2.library.entity.BookInventory;
import com.learning2.library.service.BookInventoryService;

@RestController 
@RequestMapping("/bookInventory")
public class BookInventoryController {

    private BookInventoryService bis;

    public BookInventoryController(BookInventoryService bis) {
        this.bis = bis;
    }
    
    @PostMapping
    public void addBookInventory(@RequestBody BookInventory bookInventory) {
        bis.addBookInventory(bookInventory);
    }

    @GetMapping("/{id}")
    public BookInventory getBookInventoryById(@PathVariable int id) {
        return bis.getBookInventoryById(id);
    }

    @GetMapping
    public List<BookInventory> getAllBookInventories() {
        return bis.getAllBookInventory();
    }

    @PutMapping("/{id}")
    public void modifyBookInventoryById(@PathVariable int id, @RequestBody ModifyBookInventoryRequest request) {
        bis.modifyBookInventoryById(id, request);
    }
    
    @DeleteMapping("/{id}")
    public void deleteBookInventoryById(@PathVariable int id) {
        bis.deleteBookInventoryById(id);
    }

    @PutMapping("/{id}/add")
    public void addNewCopiesById(@PathVariable int id, @RequestBody int newCopies) {
        bis.addNewCopies(id, newCopies);
    }

    @PutMapping("/{id}/return")
    public void returnNewCopiesById(@PathVariable int id, @RequestBody int returnCopies) {
        bis.returnCopies(id, returnCopies);
    }

}

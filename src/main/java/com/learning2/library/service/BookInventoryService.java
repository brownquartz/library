package com.learning2.library.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.learning2.library.dto.ModifyBookInventoryRequest;
import com.learning2.library.entity.Book;
import com.learning2.library.entity.BookInventory;
import com.learning2.library.exception.BadRequestException;
import com.learning2.library.exception.ForbiddenException;
import com.learning2.library.exception.NotFoundException;
import com.learning2.library.repository.BookInventoryRepository;

@Service 
public class BookInventoryService {
    BookInventoryRepository bir;
    BookService bos;
    
    public BookInventoryService(BookInventoryRepository bir, BookService bos) {
        this.bir = bir;
        this.bos = bos;
    }

    public void addBookInventory(BookInventory bookInventory) {
        if (bookInventory.getBook() == null)
            throw new ForbiddenException("Bookが指定されていません");
        Book book = bos.getBookById(bookInventory.getBook().getId());
        bookInventory.setBook(book);
        bookInventory.setAvailableCopies(bookInventory.getTotalCopies());
        bir.save(bookInventory);    
    }

    public BookInventory getBookInventoryById(int id) {
        return bir.findById(id).orElseThrow(() -> new NotFoundException("not exist id"));
    }

    public List<BookInventory> getAllBookInventory() {
        return bir.findAll();
    }

    public void modifyBookInventoryById(int id, ModifyBookInventoryRequest request) {
        BookInventory before = getBookInventoryById(id);
        
        if (request.getTotalCopies() != null)
            before.setTotalCopies(request.getTotalCopies());
        if (request.getAvailableCopies() != null)
            before.setAvailableCopies(request.getAvailableCopies());
        
        validateCopies(before.getTotalCopies(), before.getAvailableCopies());
        bir.save(before);
        
    }

    public void deleteBookInventoryById(int id) {
        bir.deleteById(id);
    }

    // 신규 입고: 둘 다 +n
    public void addNewCopies(int id, int count) {
        BookInventory before = getBookInventoryById(id);
        before.setTotalCopies(before.getTotalCopies() + count);
        before.setAvailableCopies(before.getAvailableCopies() + count);
        bir.save(before);
    }

    // 반납: availableCopies만 +1 (또는 +n, 한번에 여러권 반납하는 경우 고려해서)
    public void returnCopies(int id, int count) {
        BookInventory before = getBookInventoryById(id);
        before.setAvailableCopies(before.getAvailableCopies() + count);
        validateCopies(before.getTotalCopies(), before.getAvailableCopies());  // 이거 어케해야되노
        bir.save(before);
    }

    public void validateCopies(int totalCopies, int availableCopies) {
        if (totalCopies < availableCopies)
            throw new BadRequestException("利用可能巻数が全体巻数より多いです。");
    }

}

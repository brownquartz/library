package com.learning2.library.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.learning2.library.entity.Librarian;
import com.learning2.library.exception.NotFoundException;
import com.learning2.library.repository.LibrarianRepository;

@Service 
public class LibrarianService {
    
    private LibrarianRepository lir;
    private PasswordEncoder pe;

    public LibrarianService(LibrarianRepository lir, PasswordEncoder pe) {
        this.lir = lir;
        this.pe = pe;
    }

    public void addLibrarian(Librarian librarian) {
        librarian.setPassword(pe.encode(librarian.getPassword()));
        lir.save(librarian);
    }

    public Librarian getLibrarianById(int id) {
        return lir.findById(id).orElseThrow(() -> new NotFoundException("not valid id"));
    }

    public List<Librarian> getAllLibrarians() {
        return lir.findAll();
    }

    public Librarian getLibrarianByAccountName(String accountName) {
        return lir.findByAccountName(accountName).orElseThrow(() -> new NotFoundException("not valid id"));
    }

    public void modifyLibrarianById(int id, Librarian librarian) {
        Librarian before = getLibrarianById(id);
        if (librarian.getPassword() != null)
            before.setPassword(pe.encode(librarian.getPassword()));
        lir.save(before);
    }

    public void deleteLibrarianById(int id) {
        lir.deleteById(id);
    }
}

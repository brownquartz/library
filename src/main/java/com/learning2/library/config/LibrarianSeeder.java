package com.learning2.library.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.learning2.library.entity.Librarian;
import com.learning2.library.repository.LibrarianRepository;

@Component
public class LibrarianSeeder implements CommandLineRunner {
    private LibrarianRepository lir;
    private PasswordEncoder pe;

    public LibrarianSeeder(LibrarianRepository lir, PasswordEncoder pe) {
        this.lir = lir;
        this.pe = pe;
    }

    @Override
    public void run(String... args) {
        if (lir.count() == 0) {
            Librarian librarian = new Librarian();
            librarian.setAccountName("admin");
            librarian.setPassword(pe.encode("admin123"));
            lir.save(librarian);
        }
    }
}

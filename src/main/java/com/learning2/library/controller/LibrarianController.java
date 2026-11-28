package com.learning2.library.controller;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learning2.library.config.JwtUtil;
import com.learning2.library.entity.Librarian;
import com.learning2.library.exception.BadRequestException;
import com.learning2.library.exception.NotFoundException;
import com.learning2.library.service.LibrarianService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;



@RestController 
@RequestMapping ("/librarian")
public class LibrarianController {
    private LibrarianService lis;
    private PasswordEncoder pe;
    private JwtUtil ju;
    
    public LibrarianController(LibrarianService lis, PasswordEncoder pe, JwtUtil ju) {
        this.lis = lis;
        this.pe = pe;
        this.ju = ju;
    }

    @PostMapping
    public void addLibrarian(@RequestBody Librarian librarian) {
        lis.addLibrarian(librarian);
    }

    @GetMapping("/{id}")
    public Librarian getLibrarianById(@PathVariable int id) {
        return lis.getLibrarianById(id);
    }

    @GetMapping
    public List<Librarian> getAllLibrarians() {
        return lis.getAllLibrarians();
    }

    @PutMapping("{id}")
    public void modifyLibrarianById(@PathVariable int id, @RequestBody Librarian librarian) {
        lis.modifyLibrarianById(id, librarian);
    }

    @DeleteMapping ("/{id}")
    public void deleteLibrarianById(@PathVariable int id) {
        lis.deleteLibrarianById(id);
    }

    @PostMapping("/login")
    public String loginLibrarian(@RequestBody Librarian memberAccount) {
        List<Librarian> memberAccounts = getAllLibrarians();
        if (memberAccounts.stream().map(Librarian::getAccountName).toList().contains(memberAccount.getAccountName())){
            Librarian candidate = lis.getLibrarianByAccountName(memberAccount.getAccountName());
            if (pe.matches(memberAccount.getPassword(), candidate.getPassword())) {
                return ju.GenerateLibrarianToken(memberAccount.getAccountName());
            }
            throw new BadRequestException("wrong password");
        }
        throw new NotFoundException("not exist AccountName");
    }
    
}

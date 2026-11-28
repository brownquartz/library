package com.learning2.library.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learning2.library.entity.Favorite;
import com.learning2.library.service.AuthService;
import com.learning2.library.service.FavoriteService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
@RequestMapping("/favorite")
public class FavoriteController {
    private FavoriteService fas;
    private AuthService aus;

    public FavoriteController(FavoriteService fas, AuthService aus) {
        this.fas = fas;
        this.aus = aus;
    }

    @PostMapping
    public void addFavorite(@RequestBody Favorite favorite) {
        aus.validateOwner(favorite.getMember().getId());
        fas.addFavorite(favorite);
    }

    @GetMapping("/{id}")
    public Favorite getFavoriteById(@PathVariable int id) {
        Favorite favorite = fas.getFavoriteById(id);
        aus.validateOwner(favorite.getMember().getId());
        return favorite;
        
    }

    @GetMapping
    public List<Favorite> getAllFavorites() {
        return fas.getAllFavorites();
    }

    @GetMapping("/bookInventory/{bookInventoryId}")
    public List<Favorite> getAllFavoritesByBookInventoryId(@PathVariable int bookInventoryId) {
        return fas.getAllFavoritesByBookInventoryId(bookInventoryId);
    }

    @GetMapping("/bookInventory/count")
    public int countFavoritesByBookInventoryId(@RequestBody int bookInventoryId) {
        return fas.countFavoritesByBookInventoryId(bookInventoryId);
    }
    

    @GetMapping("/member/{memberId}")
    public List<Favorite> getAllFavoritesByMemberId(@PathVariable int memberId) {
        aus.validateOwner(memberId);
        return fas.getAllFavoritesByMemberId(memberId);
    }

    @DeleteMapping("/{id}")
    public void deleteFavoriteById(@PathVariable int id) {
        aus.validateOwner(getFavoriteById(id).getMember().getId());
        fas.deleteFavorite(id);
    }
    
}

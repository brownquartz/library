package com.learning2.library.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity 
public class Favorite {
    @GeneratedValue 
    @Id 
    private int id;

    @ManyToOne 
    private BookInventory bookInventory;

    @ManyToOne 
    private Member member;

    private LocalDateTime favoriteDate;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public BookInventory getBookInventory() {
        return bookInventory;
    }

    public void setBookInventory(BookInventory bookInventory) {
        this.bookInventory = bookInventory;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public LocalDateTime getFavoriteDate() {
        return favoriteDate;
    }

    public void setFavoriteDate(LocalDateTime favoriteDate) {
        this.favoriteDate = favoriteDate;
    }
    
}

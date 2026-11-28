package com.learning2.library.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity 
public class Loan {
    @GeneratedValue
    @Id 
    private int id;

    private LocalDate startDate;

    private LocalDate expireDate;

    private LocalDate returnedDate;

    private Boolean returned;

    @ManyToOne
    private BookInventory bookInventory;

    @ManyToOne 
    private Member member;

    private Integer renewalDuration;

    private Boolean overdueCounted;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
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

    public LocalDate getExpireDate() {
        return expireDate;
    }

    public void setExpireDate(LocalDate expireDate) {
        this.expireDate = expireDate;
    }

    public LocalDate getReturnedDate() {
        return returnedDate;
    }

    public void setReturnedDate(LocalDate returnedDate) {
        this.returnedDate = returnedDate;
    }

    public Integer getRenewalDuration() {
        return renewalDuration;
    }

    public void setRenewalDuration(Integer renewalDuration) {
        this.renewalDuration = renewalDuration;
    }

    public Boolean isReturned() {
        return returned;
    }

    public void setReturned(Boolean returned) {
        this.returned = returned;
    }

    public Boolean getOverdueCounted() {
        return overdueCounted;
    }

    public void setOverdueCounted(Boolean overdueCounted) {
        this.overdueCounted = overdueCounted;
    }
}

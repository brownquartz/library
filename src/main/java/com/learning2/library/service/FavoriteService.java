package com.learning2.library.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.learning2.library.entity.Favorite;
import com.learning2.library.exception.BadRequestException;
import com.learning2.library.exception.NotFoundException;
import com.learning2.library.repository.FavoriteRepository;

@Service 
public class FavoriteService {
    private FavoriteRepository far;

    public FavoriteService(FavoriteRepository far) {
        this.far = far;
    }

    public void addFavorite(Favorite favorite) {
        if (isAddedFavorite(favorite.getBookInventory().getId(), favorite.getMember().getId()))
            throw new BadRequestException("already Added");
        favorite.setFavoriteDate(LocalDateTime.now());
        far.save(favorite);
    }

    private boolean isAddedFavorite(int bookInventoryId, int memberId) {
        return far.existsByBookInventory_IdAndMember_Id(bookInventoryId, memberId);
    }

    public Favorite getFavoriteById(int id) {
        return far.findById(id).orElseThrow(() -> new NotFoundException("not found id"));
    }

    public List<Favorite> getAllFavorites() {
        return far.findAll();
    }

    public List<Favorite> getAllFavoritesByMemberId(int memberId) {
        return far.findByMember_Id(memberId);
    }

    public List<Favorite> getAllFavoritesByBookInventoryId(int bookInventoryId) {
        return far.findByBookInventory_Id(bookInventoryId);
    }

    public void deleteFavorite(int id) {
        far.deleteById(id);
    }

    public int countFavoritesByBookInventoryId(int bookInventoryId) {
        return far.countByBookInventory_id(bookInventoryId);
    }
    
}

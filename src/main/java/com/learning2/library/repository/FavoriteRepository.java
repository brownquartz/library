package com.learning2.library.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learning2.library.entity.Favorite;

public interface FavoriteRepository extends JpaRepository<Favorite, Integer> {

    List<Favorite> findByBookInventory_Id(int bookInventory_id);

    List<Favorite> findByMember_Id(int member_id);

    boolean existsByBookInventory_IdAndMember_Id(int bookInventory_id, int member_id);

    int countByBookInventory_id(int bookInventory_id);
}

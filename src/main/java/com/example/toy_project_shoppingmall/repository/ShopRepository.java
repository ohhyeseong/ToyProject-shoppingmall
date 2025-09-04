package com.example.toy_project_shoppingmall.repository;

import com.example.toy_project_shoppingmall.entity.ShopUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface ShopRepository extends JpaRepository<ShopUser, Integer> {
    Optional<ShopUser> findByUserEmail(String userEmail);
}

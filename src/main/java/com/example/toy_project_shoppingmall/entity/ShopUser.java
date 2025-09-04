package com.example.toy_project_shoppingmall.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Builder
@Entity
public class ShopUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String userEmail;

    @Column(nullable = false)
    private String passWord;

    @Column(nullable = false)
    private String userName;


}

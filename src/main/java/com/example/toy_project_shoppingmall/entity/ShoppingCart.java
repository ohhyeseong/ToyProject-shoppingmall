package com.example.toy_project_shoppingmall.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class ShoppingCart {

    @Id  // 이 필드가 기본 키임을 명시
    @GeneratedValue  // ID 값을 자동으로 생성
    private Long id; // 게시글의 고유한 번호
}

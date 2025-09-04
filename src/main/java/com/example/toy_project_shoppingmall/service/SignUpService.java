package com.example.toy_project_shoppingmall.service;

import com.example.toy_project_shoppingmall.dto.SignUpRequestDto;
import com.example.toy_project_shoppingmall.entity.ShopUser;
import com.example.toy_project_shoppingmall.repository.ShopRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

import javax.swing.*;

@Getter
@Setter
@Service
@RequiredArgsConstructor
public class SignUpService {

    private final ShopRepository shopRepository;

    public void signUp(SignUpRequestDto dto) {

        ShopUser user = ShopUser.builder()
                .userEmail(dto.getUserEmail())
                .passWord(dto.getPassWord())
                .userName(dto.getUserName())
                .build();

        shopRepository.save(user);
    }
}

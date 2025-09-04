package com.example.toy_project_shoppingmall.service;

import com.example.toy_project_shoppingmall.dto.SignInRequesDto;
import com.example.toy_project_shoppingmall.entity.ShopUser;
import com.example.toy_project_shoppingmall.repository.ShopRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Getter
@Setter
@RequiredArgsConstructor
@Service
public class SignInService {

    private final ShopRepository shopRepository;

    public boolean signin(SignInRequesDto dto){

        // 이메일로 사용자 찾기
        Optional<ShopUser> userOptional = shopRepository.findByUserEmail(dto.getUserEmail());

        // 사용자가 존재하는지?
        if(userOptional.isPresent()){
            ShopUser user = userOptional.get();

            // 비밀번호가 일치하면로그인 성공
            if(user.getPassWord().equals(dto.getPassWord())) {
                return true; // 성공
            }
        } return false; //실패

    }
}

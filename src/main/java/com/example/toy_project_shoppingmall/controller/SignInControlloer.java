package com.example.toy_project_shoppingmall.controller;

import com.example.toy_project_shoppingmall.dto.SignInRequesDto;
import com.example.toy_project_shoppingmall.service.SignInService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@RequiredArgsConstructor
@Controller
public class SignInControlloer {

    private final SignInService signInService;

    @GetMapping("/signin")
    public String signinview() {
        return "signin";
    };

    @PostMapping("/signin")
    public String signin(SignInRequesDto dto) {
       boolean isLoginSuccess = signInService.signin(dto);

        // 로그인에 성공한다면
       if (isLoginSuccess) {
           return "redirect:/"; //메인 페이지로 이동
       } else {
           return "redirect:/signin?error"; // 실패시 다시 로그인 화면으로
       }

    };
}

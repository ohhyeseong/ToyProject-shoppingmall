package com.example.toy_project_shoppingmall.controller;

import com.example.toy_project_shoppingmall.dto.SignUpRequestDto;
import com.example.toy_project_shoppingmall.service.SignUpService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@RequiredArgsConstructor
@Controller
public class SignUpContrlloer {

    private final SignUpService signUpService;

    @GetMapping("/signup")
    public String signupview() {
        return "signup";
    }

    @PostMapping("/signup")
    public String signup(SignUpRequestDto dto) {
        signUpService.signUp(dto);
        return "redirect:/";
    }
}

package com.example.toy_project_shoppingmall.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class SignInRequesDto {

    private String userEmail;
    private String passWord;
}

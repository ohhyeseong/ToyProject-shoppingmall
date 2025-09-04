package com.example.toy_project_shoppingmall.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter // 필드에 접근하고 값을 설정 할 수 있는 메서드를 자동으로 만들어줌
@Setter // 필드에 접근하고 값을 설정 할 수 있는 메서드를 자동으로 만들어줌
@NoArgsConstructor // 기본 생성자를 자동으로 만들어 준다.
public class SignUpRequestDto {

    private String userEmail;
    private String passWord;
    private String userName;
}

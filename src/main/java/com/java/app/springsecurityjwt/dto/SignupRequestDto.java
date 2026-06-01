package com.java.app.springsecurityjwt.dto;

import com.java.app.springsecurityjwt.enums.Role;
import lombok.Data;

@Data
public class SignupRequestDto {
    String name;
    String email;
    String password;
    Role role;
}
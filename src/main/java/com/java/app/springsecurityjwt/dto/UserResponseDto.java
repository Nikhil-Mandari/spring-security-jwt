package com.java.app.springsecurityjwt.dto;

import com.java.app.springsecurityjwt.enums.Role;
import lombok.Data;

@Data
public class UserResponseDto {

    Integer id;

    String name;

    String email;

    Role role;

}
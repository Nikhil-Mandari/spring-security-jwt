package com.java.app.springsecurityjwt.service;

import com.java.app.springsecurityjwt.dto.UserResponseDto;
import com.java.app.springsecurityjwt.entity.User;
import com.java.app.springsecurityjwt.exceptions.UserNotFoundException;

public interface UserService {
    UserResponseDto save(User user) throws UserNotFoundException;

      User findByEmail(String email) throws UserNotFoundException;
    boolean existsByEmail(String email);
}
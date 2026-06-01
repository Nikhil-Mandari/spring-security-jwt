package com.java.app.springsecurityjwt.service;


import com.java.app.springsecurityjwt.dto.AuthResponseDto;
import com.java.app.springsecurityjwt.dto.LoginRequestDto;
import com.java.app.springsecurityjwt.dto.SignupRequestDto;
import com.java.app.springsecurityjwt.dto.UserResponseDto;
import com.java.app.springsecurityjwt.exceptions.InvalidCredentialsException;
import com.java.app.springsecurityjwt.exceptions.UserExistsException;
import com.java.app.springsecurityjwt.exceptions.UserNotFoundException;

public interface AuthService {
    AuthResponseDto login(LoginRequestDto loginRequestDto) throws UserNotFoundException, InvalidCredentialsException;
    UserResponseDto signup(SignupRequestDto signupRequestDto) throws UserExistsException;
}
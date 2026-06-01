package com.java.app.springsecurityjwt.controller;

import com.java.app.springsecurityjwt.dto.AuthResponseDto;
import com.java.app.springsecurityjwt.dto.LoginRequestDto;
import com.java.app.springsecurityjwt.dto.SignupRequestDto;
import com.java.app.springsecurityjwt.dto.UserResponseDto;
import com.java.app.springsecurityjwt.exceptions.InvalidCredentialsException;
import com.java.app.springsecurityjwt.exceptions.UserExistsException;
import com.java.app.springsecurityjwt.exceptions.UserNotFoundException;
import com.java.app.springsecurityjwt.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping("/api/auth")

@RequiredArgsConstructor

public class AuthController {

    private final AuthService authService;

    /*
        LOGIN
     */

    @PostMapping("/login")

    public ResponseEntity<AuthResponseDto>
    login(

            @RequestBody
            LoginRequestDto loginRequestDto

    ) throws UserNotFoundException,
            InvalidCredentialsException {

        return ResponseEntity.ok(

                authService.login(
                        loginRequestDto
                )
        );
    }

    /*
        SIGNUP
     */

    @PostMapping("/signup")

    public ResponseEntity<UserResponseDto>
    signup(

            @RequestBody
            SignupRequestDto signupRequestDto

    ) throws UserExistsException {

        return ResponseEntity.status(HttpStatus.CREATED)

                .body(

                        authService.signup(
                                signupRequestDto
                        )
                );
    }
}
package com.mahedi.security_practice_app.controller;


import com.mahedi.security_practice_app.dto.ApiResponse;
import com.mahedi.security_practice_app.dto.request.LoginRequest;
import com.mahedi.security_practice_app.dto.request.RegisterRequest;
import com.mahedi.security_practice_app.dto.response.LoginResponse;
import com.mahedi.security_practice_app.dto.response.UserResponse;
import com.mahedi.security_practice_app.service.JwtService;
import com.mahedi.security_practice_app.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;


    public AuthController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService=jwtService;
    }


    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<UserResponse> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {

        UserResponse response = userService.registerUser(registerRequest);
        return ApiResponse.success("User registered successfully.", response);
    }


    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest) {

        LoginResponse response = jwtService.login(loginRequest);
        return ApiResponse.success("Login successfull!", response);
    }
}

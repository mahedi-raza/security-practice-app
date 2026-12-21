package com.mahedi.security_practice_app.controller;


import com.mahedi.security_practice_app.dto.ApiResponse;
import com.mahedi.security_practice_app.dto.request.RegisterRequest;
import com.mahedi.security_practice_app.dto.response.UserResponse;
import com.mahedi.security_practice_app.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<UserResponse> registerUser(@Valid @RequestBody RegisterRequest registerRequest) {

        UserResponse response = userService.registerUser(registerRequest);
        return ApiResponse.success("User registered successfully.", response);
    }
}

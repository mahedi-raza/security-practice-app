package com.mahedi.security_practice_app.controller;


import com.mahedi.security_practice_app.dto.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/api/public")
    public ApiResponse<String> publicApi() {
        return ApiResponse.success("This is a public API.", "Public Data");
    }


    @GetMapping("/api/admin")
    public ApiResponse<String> adminApi() {
        return ApiResponse.success("This is an admin API.", "Admin Dashboard Data");
    }
}

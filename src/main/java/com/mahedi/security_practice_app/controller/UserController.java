package com.mahedi.security_practice_app.controller;


import com.mahedi.security_practice_app.dto.ApiResponse;
import com.mahedi.security_practice_app.dto.response.UserResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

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

    @GetMapping("/api/me")
    public ApiResponse<UserResponse> currentUser() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        List<String> authorities = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        UserResponse userResponse = new UserResponse(username, authorities);
        userResponse.getUsername();
        userResponse.getAuthorities();

        return ApiResponse.success("Current user details retrieved successfully.", userResponse);
    }



    @GetMapping("/api/csrf")
    public CsrfToken csrf(CsrfToken token) {
        return token;
    }
}

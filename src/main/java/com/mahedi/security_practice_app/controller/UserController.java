package com.mahedi.security_practice_app.controller;


import com.mahedi.security_practice_app.dto.ApiResponse;
import com.mahedi.security_practice_app.dto.response.UserResponse;
import com.mahedi.security_practice_app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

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


    // retrieve a requested user profile
    @GetMapping("/api/users/{username}")
    public ApiResponse<UserResponse> getUserProfile(@PathVariable String username) {
        UserResponse user = userService.getUserProfile(username);
        return  ApiResponse.success("User profile fetched successfully!", user);
    }



    @GetMapping("/api/csrf")
    public CsrfToken csrf(CsrfToken token) {
        return token;
    }
}

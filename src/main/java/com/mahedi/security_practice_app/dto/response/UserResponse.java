package com.mahedi.security_practice_app.dto.response;

import java.util.List;

public class UserResponse {

    String username;
    List<String> authorities;

    public UserResponse(String username, List<String> authorities) {
        this.username = username;
        this.authorities = authorities;
    }

    public UserResponse(String username) {
    }

    public String getUsername() {
        return username;
    }

    public List<String> getAuthorities() {
        return authorities;
    }


}

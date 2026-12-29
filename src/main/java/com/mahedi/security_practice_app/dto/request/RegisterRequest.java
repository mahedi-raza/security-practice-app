package com.mahedi.security_practice_app.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegisterRequest {


    @NotBlank(message = "Username is required")
    @Size(min=3, max=30, message="Username must contain 3 to 30 characters")
    @Pattern(regexp = "[a-zA-Z0-9_]+", message = "Invalid Username")
    private String username;



    @NotBlank(message = "Password is required")
    @Pattern(regexp = "[ -~]{12,72}",
    message = "Password must contain 12 to 72 printable ASCII characters")
    private String password;



    public RegisterRequest(){}

    public RegisterRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

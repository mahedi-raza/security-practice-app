package com.mahedi.security_practice_app.service;

import com.mahedi.security_practice_app.dto.request.RegisterRequest;
import com.mahedi.security_practice_app.dto.response.UserResponse;

public interface UserService {

    // register a new app user
    UserResponse registerUser(RegisterRequest registerRequest);

    // retrieve a user profile
    UserResponse getUserProfile(String username);

}

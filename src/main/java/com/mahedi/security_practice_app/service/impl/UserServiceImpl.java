package com.mahedi.security_practice_app.service.impl;

import com.mahedi.security_practice_app.Roles;
import com.mahedi.security_practice_app.dto.request.RegisterRequest;
import com.mahedi.security_practice_app.dto.response.UserResponse;
import com.mahedi.security_practice_app.entity.AppUser;
import com.mahedi.security_practice_app.exception.DuplicateUserException;
import com.mahedi.security_practice_app.repository.UserRepository;
import com.mahedi.security_practice_app.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;


@Service
public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    @Transactional
    public UserResponse registerUser(RegisterRequest registerRequest) {

        if (userRepository.existsByUsername(registerRequest.getUsername())) {
            throw new DuplicateUserException("Username '" + registerRequest.getUsername() + "' is already registered.");
        }

        AppUser user = new AppUser();
        user.setUsername(registerRequest.getUsername());
        user.setPasswordHash(passwordEncoder.encode(registerRequest.getPassword()));

        // assign the role
        user.setRole(Roles.USER);

        AppUser savedUser = userRepository.saveAndFlush(user);
        return toResponse(savedUser);
    }


    @Override
    @PreAuthorize(
            "#username == authentication.name or hasAuthority('USER_READ')"
    )
    @Transactional(readOnly = true)
    public UserResponse getUserProfile(String username) {
        AppUser user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NoSuchElementException("User not found with username: " + username));

        return toResponse(user);
    }


    // convert a db entity to a API response
    private UserResponse toResponse(AppUser user) {
        return new UserResponse(
                user.getUsername(),
                List.of("ROLE_" + user.getRole().name()));
    }



}

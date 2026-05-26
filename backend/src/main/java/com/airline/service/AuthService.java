package com.airline.service;

import com.airline.dto.auth.LoginRequest;
import com.airline.dto.auth.RegisterRequest;

import com.airline.model.User;

import com.airline.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;
import com.airline.security.JwtUtil;

import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    // Register User
    public String register(
            RegisterRequest request
    ) {

        if (
                userRepository.findByUsername(
                        request.getUsername()
                ).isPresent()
        ) {
            return "Username already exists";
        }

        User user = new User();

        user.setUsername(
                request.getUsername()
        );

        user.setEmail(
                request.getEmail()
        );

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        user.setRole("USER");

        userRepository.save(user);

        return "User Registered Successfully";
    }

    // Login User
    public String login(
            LoginRequest request
    ) {

        User user = userRepository
                .findByUsername(
                        request.getUsername()
                )
                .orElse(null);

        if (user == null) {
            return "User not found";
        }

        boolean matches =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );

        if (!matches) {
            return "Invalid Password";
        }

        return jwtUtil.generateToken(
                user.getUsername()
        );
    }
}
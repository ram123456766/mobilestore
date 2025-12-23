package com.mobilestore.service.impl;

import com.mobilestore.dto.LoginRequest;
import com.mobilestore.dto.RegisterRequest;
import com.mobilestore.entity.AppUser;
import com.mobilestore.repository.UserRepository;
import com.mobilestore.security.JwtUtil;
import com.mobilestore.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public String register(RegisterRequest request) {

        if (userRepo.findByEmail(request.getEmail()) != null) {
            throw new RuntimeException("Email already registered");
        }

        AppUser user = new AppUser();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepo.save(user);

        return "User registered successfully";
    }

    @Override
    public String login(LoginRequest request) {

        AppUser user = userRepo.findByEmail(request.getEmail());
        if (user == null) {
            throw new RuntimeException("Invalid email");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        // Return JWT token
        return jwtUtil.generateToken(user.getEmail());
    }
}

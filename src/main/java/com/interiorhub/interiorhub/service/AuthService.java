package com.interiorhub.interiorhub.service;

import com.interiorhub.interiorhub.dto.LoginRequest;
import com.interiorhub.interiorhub.dto.RegisterRequest;
import com.interiorhub.interiorhub.entity.Role;
import com.interiorhub.interiorhub.entity.User;
import com.interiorhub.interiorhub.repository.UserRepository;
import com.interiorhub.interiorhub.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public String register(RegisterRequest request) {
        User user = new User();
        user.setName(request.name);
        user.setEmail(request.email);
        user.setPassword(passwordEncoder.encode(request.password));
        user.setRole(Role.valueOf(request.role));
        user.setCity(request.city);
        user.setPhone(request.phone);

        userRepo.save(user);
        return "User registered successfully";
    }

    public String login(LoginRequest request) {
        User user = userRepo.findByEmail(request.email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtUtil.generateToken(user.getEmail());
    }
}
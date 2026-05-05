package com.maincrafts.contactmanagement.service;

import com.maincrafts.contactmanagement.model.User;
import com.maincrafts.contactmanagement.repository.UserRepository;
import com.maincrafts.contactmanagement.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepo;
    private final JwtUtil jwtUtil;

    public String register(User user) {
        userRepo.save(user);
        return "User Registered";
    }

    public String login(String username, String password) {
        User user = userRepo.findByUsername(username)
                .orElseThrow();

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtUtil.generateToken(username);
    }
}
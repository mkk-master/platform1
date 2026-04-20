package com.group11.edu.service;

import com.group11.edu.controller.auth.dto.LoginRequest;
import com.group11.edu.controller.auth.dto.LoginResponse;
import com.group11.edu.entity.User;
import com.group11.edu.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthService {

    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final List<User> mockUsers;

    public AuthService(JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
        this.mockUsers = List.of(
                new User(1L, "admin", passwordEncoder.encode("admin123"), "ADMIN"),
                new User(2L, "student1", passwordEncoder.encode("123456"), "STUDENT"),
                new User(3L, "teacher1", passwordEncoder.encode("123456"), "TEACHER")
        );
    }

    public LoginResponse login(LoginRequest request) {
        User matched = mockUsers.stream()
                .filter(user -> user.username().equals(request.username()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Username or password is incorrect"));

        boolean passwordOk = passwordEncoder.matches(request.password(), matched.passwordHash());
        if (!passwordOk) {
            throw new IllegalArgumentException("Username or password is incorrect");
        }

        String token = jwtUtil.generateToken(matched.id(), matched.username(), matched.role());
        return new LoginResponse(token, matched.username(), matched.role());
    }
}

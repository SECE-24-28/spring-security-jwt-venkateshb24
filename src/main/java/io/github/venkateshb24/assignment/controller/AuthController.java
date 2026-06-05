package io.github.venkateshb24.assignment.controller;

import io.github.venkateshb24.assignment.model.AuthRequest;
import io.github.venkateshb24.assignment.util.JwtUtil;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request) {

        if ("admin".equals(request.getUsername())
                && "password".equals(request.getPassword())) {

            return jwtUtil.generateToken(request.getUsername());
        }

        return "Invalid Credentials!";
    }
}
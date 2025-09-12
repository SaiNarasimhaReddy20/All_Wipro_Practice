package com.example.controller;


import com.example.entity.User;
import com.example.security.JwtUtil;
import com.example.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    private final UserService userService;
    private final JwtUtil jwtUtil;

    public AuthController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping(value = "/register", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<?> register(@RequestBody Map<String, String> req) {
        try {
            User user = userService.registerUser(
                    req.get("username"),
                    req.get("password"),
                    req.get("email"),
                    req.get("role")
            );
            String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
            return ResponseEntity.ok(token);
        } catch (Exception e) {
            String message = e.getMessage() != null ? e.getMessage() : "Registration failed";
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(message);
        }
    }

    @PostMapping(value = "/login", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<?> login(@RequestBody Map<String, String> req) {
        try {
            User user = userService.authenticateUser(req.get("username"), req.get("password"));
            String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
            return ResponseEntity.ok(token);
        } catch (RuntimeException e) {
            String message = e.getMessage() != null ? e.getMessage() : "Unauthorized";
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(message);
        }
    }
}
package com.example.controller;



import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.User;
import com.example.service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*") // Allow CORS for all origins (adjust if needed)
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ==========================
    // Register a new user
    // ==========================
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        try {
            User savedUser = userService.registerUser(
                user.getUsername(),
                user.getPassword(),
                user.getEmail(),
                user.getRole()
            );
            return ResponseEntity.ok(savedUser);
        } catch (Exception e) {
            // Return structured error for client (Java 8 compatible)
            Map<String, String> errorBody = new HashMap<>();
            errorBody.put("error", e.getMessage() != null ? e.getMessage() : "Registration failed");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorBody);
        }
    }



    // ==========================
    // Login endpoint
    // ==========================
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> request) {
        try {
            String username = request.get("username");
            String password = request.get("password");

            Map<String, String> response = userService.loginUser(username, password);

            return ResponseEntity.ok(response); // ✅ Now returns JSON with token + role
        } catch (RuntimeException e) {
            Map<String, String> errorBody = new HashMap<>();
            errorBody.put("error", e.getMessage() != null ? e.getMessage() : "Unauthorized");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorBody);
        }
    }



    // ==========================
    // Get user by ID
    // ==========================
    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user != null) return ResponseEntity.ok(user);
        return ResponseEntity.notFound().build();
    }

    // ==========================
    // Get user by username (for auth.js role check)
    // ==========================
    @GetMapping("/username/{username}")
    public ResponseEntity<?> getUserByUsername(@PathVariable String username) {
        User user = userService.getUserByUsername(username);
        if (user != null) return ResponseEntity.ok(user);
        return ResponseEntity.notFound().build();
    }
}

package com.example.controller;


import com.example.dto.LoginRequest;
import com.example.security.JwtUtil;
import com.example.service.OwnerService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final OwnerService ownerService;

    public AuthController(AuthenticationManager authenticationManager, 
                         JwtUtil jwtUtil, OwnerService ownerService) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.ownerService = ownerService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                loginRequest.getUsername(), 
                loginRequest.getPassword()
            )
        );

        String username = authentication.getName();
        String role = "OWNER"; // Or fetch from service if you have multiple roles
        
        String token = jwtUtil.generateToken(username, role);
        
        return ResponseEntity.ok().body(java.util.Map.of(
            "token", token,
            "username", username,
            "role", role
        ));
    }
}
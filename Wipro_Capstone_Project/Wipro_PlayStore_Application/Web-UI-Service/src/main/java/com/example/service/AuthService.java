package com.example.service;



import com.example.config.JwtUtil;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    private final WebClient webClient;
    private final JwtUtil jwtUtil;

    public AuthService(WebClient.Builder webClientBuilder, JwtUtil jwtUtil) {
        this.webClient = webClientBuilder.baseUrl("http://user-service:8081").build();
        this.jwtUtil = jwtUtil;
    }

    public Mono<String> login(String username, String password) {
        Map<String, String> loginRequest = new HashMap<>();
        loginRequest.put("username", username);
        loginRequest.put("password", password);

        return webClient.post()
                .uri("/api/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(loginRequest)
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), 
                         response -> Mono.error(new RuntimeException("Authentication failed")))
                .bodyToMono(Map.class)
                .map(response -> {
                    if (response.containsKey("token")) {
                        return (String) response.get("token");
                    }
                    throw new RuntimeException("No token in response");
                });
    }

    public Mono<String> register(String username, String password, String email, String role) {
        Map<String, String> registerRequest = new HashMap<>();
        registerRequest.put("username", username);
        registerRequest.put("password", password);
        registerRequest.put("email", email);
        registerRequest.put("role", role);

        return webClient.post()
                .uri("/api/auth/register")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(registerRequest)
                .retrieve()
                .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(), 
                         response -> Mono.error(new RuntimeException("Registration failed")))
                .bodyToMono(Map.class)
                .map(response -> {
                    if (response.containsKey("token")) {
                        return (String) response.get("token");
                    }
                    throw new RuntimeException("No token in response");
                });
    }
}
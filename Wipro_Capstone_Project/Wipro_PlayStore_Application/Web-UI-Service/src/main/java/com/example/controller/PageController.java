package com.example.controller;


import com.example.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.net.URI;

@Controller
public class PageController {

    private final AuthService authService;

    public PageController(AuthService authService) {
        this.authService = authService;
    }

    // Auth Pages
    @GetMapping("/")
    public Mono<String> home() {
        return Mono.just("home");
    }

    @GetMapping("/login")
    public Mono<String> login() {
        return Mono.just("login");
    }

    @GetMapping("/register")
    public Mono<String> register() {
        return Mono.just("register");
    }

    @PostMapping("/login")
    public Mono<Void> handleLogin(@RequestParam String username, 
                                 @RequestParam String password,
                                 ServerWebExchange exchange) {
        return authService.login(username, password)
                .flatMap(token -> {
                    exchange.getResponse().getHeaders().add("Authorization", "Bearer " + token);
                    exchange.getResponse().setStatusCode(HttpStatus.SEE_OTHER);
                    exchange.getResponse().getHeaders().setLocation(URI.create("/user-dashboard"));
                    return exchange.getResponse().setComplete();
                })
                .switchIfEmpty(Mono.defer(() -> {
                    exchange.getResponse().setStatusCode(HttpStatus.SEE_OTHER);
                    exchange.getResponse().getHeaders().setLocation(URI.create("/login?error"));
                    return exchange.getResponse().setComplete();
                }));
    }

    @PostMapping("/register")
    public Mono<Void> handleRegister(@RequestParam String username,
                                    @RequestParam String password,
                                    @RequestParam String email,
                                    @RequestParam String role,
                                    ServerWebExchange exchange) {
        return authService.register(username, password, email, role)
                .flatMap(token -> {
                    exchange.getResponse().getHeaders().add("Authorization", "Bearer " + token);
                    exchange.getResponse().setStatusCode(HttpStatus.SEE_OTHER);
                    exchange.getResponse().getHeaders().setLocation(URI.create("/user-dashboard"));
                    return exchange.getResponse().setComplete();
                })
                .switchIfEmpty(Mono.defer(() -> {
                    exchange.getResponse().setStatusCode(HttpStatus.SEE_OTHER);
                    exchange.getResponse().getHeaders().setLocation(URI.create("/register?error"));
                    return exchange.getResponse().setComplete();
                }));
    }

    // User Pages
    @GetMapping("/user-dashboard")
    public Mono<String> userDashboard() {
        return Mono.just("user-dashboard");
    }

    @GetMapping("/app-detail/{id}")
    public Mono<String> appDetail(@PathVariable String id) {
        return Mono.just("app-detail");
    }

    @GetMapping("/category/{name}")
    public Mono<String> category(@PathVariable String name) {
        return Mono.just("category");
    }

    @GetMapping("/search-results")
    public Mono<String> searchResults() {
        return Mono.just("search-results");
    }

    @GetMapping("/notifications")
    public Mono<String> notifications() {
        return Mono.just("notifications");
    }

    // Admin Pages
    @GetMapping("/admin-dashboard")
    public Mono<String> adminDashboard() {
        return Mono.just("admin-dashboard");
    }

    @GetMapping("/manage-apps")
    public Mono<String> manageApps() {
        return Mono.just("manage-apps");
    }

    @GetMapping("/app-form")
    public Mono<String> appForm() {
        return Mono.just("app-form");
    }

    @GetMapping("/app-form/{id}")
    public Mono<String> editApp(@PathVariable String id) {
        return Mono.just("app-form");
    }

    // Error Page
    @GetMapping("/error")
    public Mono<String> error() {
        return Mono.just("error");
    }
}
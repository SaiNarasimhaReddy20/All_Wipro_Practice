package com.example.client;



import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "user-service", fallback = UserServiceFallback.class)
public interface UserServiceClient {
    
    @GetMapping("/api/users/{id}")
    @CircuitBreaker(name = "userService", fallbackMethod = "getUserByIdFallback")
    UserDTO getUserById(@PathVariable Long id);
    
    @GetMapping("/api/users/username/{username}")
    @CircuitBreaker(name = "userService", fallbackMethod = "getUserByUsernameFallback")
    UserDTO getUserByUsername(@PathVariable String username);

    // Fallback methods
    default UserDTO getUserByIdFallback(Long id, Throwable throwable) {
        return createDefaultUserDTO();
    }
    
    default UserDTO getUserByUsernameFallback(String username, Throwable throwable) {
        return createDefaultUserDTO();
    }
    
    private UserDTO createDefaultUserDTO() {
        return new UserDTO(0L, "unknown", "unknown@example.com", "USER", null, null);
    }
}
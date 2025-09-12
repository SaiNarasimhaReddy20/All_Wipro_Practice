package com.example.client;


import com.example.config.FeignConfig;
import com.example.dto.AppDTO;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

@FeignClient(
    name = "owner-service", 
    configuration = FeignConfig.class,  // ADD THIS for JWT
    fallback = OwnerServiceFallback.class
)
public interface OwnerServiceClient {
    
    @GetMapping("/api/owners/apps/{id}")
    @CircuitBreaker(name = "ownerService", fallbackMethod = "getAppFallback")
    AppDTO getAppById(@PathVariable Long id, @RequestHeader("Authorization") String token);
    
    @GetMapping("/api/owners/apps/category/{category}")
    @CircuitBreaker(name = "ownerService", fallbackMethod = "getAppsByCategoryFallback")
    List<AppDTO> getAppsByCategory(@PathVariable String category, @RequestHeader("Authorization") String token);
    
    @GetMapping("/api/owners/apps/search/{query}")
    @CircuitBreaker(name = "ownerService", fallbackMethod = "searchAppsFallback")
    List<AppDTO> searchApps(@PathVariable String query, @RequestHeader("Authorization") String token);
    
    @GetMapping("/api/owners/apps/rating/{minRating}")
    @CircuitBreaker(name = "ownerService", fallbackMethod = "getAppsByRatingFallback")
    List<AppDTO> getAppsByRating(@PathVariable Double minRating, @RequestHeader("Authorization") String token);
    
    default AppDTO getAppFallback(Long id, String token, Throwable throwable) {
        return new AppDTO();
    }
    
    default List<AppDTO> getAppsByCategoryFallback(String category, String token, Throwable throwable) {
        return List.of();
    }
    
    default List<AppDTO> searchAppsFallback(String query, String token, Throwable throwable) {
        return List.of();
    }
    
    default List<AppDTO> getAppsByRatingFallback(Double minRating, String token, Throwable throwable) {
        return List.of();
    }
}
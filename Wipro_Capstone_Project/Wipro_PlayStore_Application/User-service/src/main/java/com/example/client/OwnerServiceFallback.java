package com.example.client;


import com.example.dto.AppDTO;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class OwnerServiceFallback implements OwnerServiceClient {

    @Override
    public AppDTO getAppById(Long id, String token) {
        System.out.println("Owner service unavailable. Fallback for appId: " + id);
        return new AppDTO(); // Return empty DTO
    }

    @Override
    public List<AppDTO> getAppsByCategory(String category, String token) {
        System.out.println("Owner service unavailable. Fallback for category: " + category);
        return Collections.emptyList();
    }

    @Override
    public List<AppDTO> searchApps(String query, String token) {
        System.out.println("Owner service unavailable. Fallback for query: " + query);
        return Collections.emptyList();
    }

    @Override
    public List<AppDTO> getAppsByRating(Double minRating, String token) {
        System.out.println("Owner service unavailable. Fallback for rating: " + minRating);
        return Collections.emptyList();
    }
}
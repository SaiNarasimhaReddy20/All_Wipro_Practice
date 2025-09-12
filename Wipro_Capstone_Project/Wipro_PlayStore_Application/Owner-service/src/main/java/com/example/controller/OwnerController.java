package com.example.controller;


import com.example.dto.AppDTO;
import com.example.dto.ReviewDTO;
import com.example.entity.App;
import com.example.entity.Review;
import com.example.service.OwnerService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/owners")
@Tag(name = "Owner Management", description = "APIs for app management by owners")
public class OwnerController {
    
    @Autowired
    private OwnerService ownerService;
    
    @PostMapping("/apps")
    @Operation(summary = "Create a new app")
    public ResponseEntity<App> createApp(@RequestBody App app) {
        App createdApp = ownerService.createApp(app);
        return ResponseEntity.ok(createdApp);
    }
    
    @GetMapping("/apps/{id}")
    @Operation(summary = "Get app by ID")
    public ResponseEntity<AppDTO> getAppById(@PathVariable Long id) {
        AppDTO app = ownerService.getAppById(id);
        return ResponseEntity.ok(app);
    }
    
    @GetMapping("/{ownerId}/apps")
    @Operation(summary = "Get all apps by owner")
    public ResponseEntity<List<AppDTO>> getAppsByOwnerId(@PathVariable Long ownerId) {
        List<AppDTO> apps = ownerService.getAppsByOwnerId(ownerId);
        return ResponseEntity.ok(apps);
    }
    
    @PutMapping("/apps/{id}")
    @Operation(summary = "Update app")
    public ResponseEntity<AppDTO> updateApp(@PathVariable Long id, @RequestBody App appDetails) {
        AppDTO updatedApp = ownerService.updateApp(id, appDetails);
        return ResponseEntity.ok(updatedApp);
    }
    
    @DeleteMapping("/apps/{id}")
    @Operation(summary = "Delete app")
    public ResponseEntity<Void> deleteApp(@PathVariable Long id) {
        ownerService.deleteApp(id);
        return ResponseEntity.noContent().build();
    }
    
    @PutMapping("/apps/{id}/visibility")
    @Operation(summary = "Toggle app visibility")
    public ResponseEntity<Void> toggleAppVisibility(@PathVariable Long id, @RequestParam Boolean visible) {
        ownerService.toggleAppVisibility(id, visible);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("/reviews")
    @Operation(summary = "Add review to app")
    public ResponseEntity<Review> addReview(@RequestBody Review review) {
        Review addedReview = ownerService.addReview(review);
        return ResponseEntity.ok(addedReview);
    }
    
    @GetMapping("/apps/{appId}/reviews")
    @Operation(summary = "Get app reviews")
    public ResponseEntity<List<ReviewDTO>> getAppReviews(@PathVariable Long appId) {
        List<ReviewDTO> reviews = ownerService.getAppReviews(appId);
        return ResponseEntity.ok(reviews);
    }
    
    @PostMapping("/apps/{appId}/download")
    @Operation(summary = "Increment download count")
    public ResponseEntity<Void> incrementDownloadCount(@PathVariable Long appId) {
        ownerService.incrementDownloadCount(appId);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/apps/search/{query}")
    @Operation(summary = "Search apps")
    public ResponseEntity<List<AppDTO>> searchApps(@PathVariable String query) {
        List<AppDTO> apps = ownerService.searchApps(query);
        return ResponseEntity.ok(apps);
    }
    
    @GetMapping("/apps/category/{category}")
    @Operation(summary = "Get apps by category")
    public ResponseEntity<List<AppDTO>> getAppsByCategory(@PathVariable String category) {
        List<AppDTO> apps = ownerService.getAppsByCategory(category);
        return ResponseEntity.ok(apps);
    }
    
    @GetMapping("/apps/rating/{minRating}")
    @Operation(summary = "Get apps by minimum rating")
    public ResponseEntity<List<AppDTO>> getAppsByRating(@PathVariable Double minRating) {
        List<AppDTO> apps = ownerService.getAppsByRating(minRating);
        return ResponseEntity.ok(apps);
    }
}
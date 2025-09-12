package com.example.service;


import com.example.client.NotificationServiceClient;
import com.example.dto.AppDTO;
import com.example.dto.ReviewDTO;
import com.example.entity.App;
import com.example.entity.Review;
import com.example.repository.AppRepository;
import com.example.repository.ReviewRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class OwnerServiceImpl implements OwnerService {
    
    @Autowired
    private AppRepository appRepository;
    
    @Autowired
    private ReviewRepository reviewRepository;
    
    @Autowired
    private NotificationServiceClient notificationServiceClient;
    
    @Override
    public App createApp(App app) {
        App savedApp = appRepository.save(app);
        return savedApp;
    }
    
    @Override
    public AppDTO getAppById(Long id) {
        App app = appRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("App not found with id: " + id));
        return convertToDTO(app);
    }
    
    @Override
    public List<AppDTO> getAppsByOwnerId(Long ownerId) {
        return appRepository.findByOwnerId(ownerId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public AppDTO updateApp(Long id, App appDetails) {
        App app = appRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("App not found with id: " + id));
        
        app.setName(appDetails.getName());
        app.setDescription(appDetails.getDescription());
        app.setReleaseDate(appDetails.getReleaseDate());
        app.setVersion(appDetails.getVersion());
        app.setCategories(appDetails.getCategories());
        
        App updatedApp = appRepository.save(app);
        return convertToDTO(updatedApp);
    }
    
    @Override
    public void deleteApp(Long id) {
        App app = appRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("App not found with id: " + id));
        appRepository.delete(app);
    }
    
    @Override
    public void toggleAppVisibility(Long id, Boolean visible) {
        App app = appRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("App not found with id: " + id));
        app.setVisible(visible);
        appRepository.save(app);
    }
    
    @Override
    @Transactional
    public Review addReview(Review review) {
        Review savedReview = reviewRepository.save(review);
        
        // Update app rating
        Double newRating = calculateAppRating(review.getApp().getId());
        App app = review.getApp();
        app.setRating(newRating);
        appRepository.save(app);
        
        return savedReview;
    }
    
    @Override
    public List<ReviewDTO> getAppReviews(Long appId) {
        return reviewRepository.findByAppId(appId).stream()
                .map(this::convertToReviewDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional
    public void incrementDownloadCount(Long appId) {
        App app = appRepository.findById(appId)
                .orElseThrow(() -> new RuntimeException("App not found with id: " + appId));
        app.setDownloadCount(app.getDownloadCount() + 1);
        appRepository.save(app);
        
        // Notify about download - NO TOKEN PARAMETER NEEDED!
        notifyAppDownloaded(appId);
    }

    @CircuitBreaker(name = "notificationService", fallbackMethod = "notifyAppDownloadedFallback")
    private void notifyAppDownloaded(Long appId) {
        notificationServiceClient.sendAppDownloadedNotification(appId);
    }

    private void notifyAppDownloadedFallback(Long appId, Throwable throwable) {
        System.out.println("Notification service unavailable. Fallback for app download: " + appId);
    }
    
    @Override
    public Double calculateAppRating(Long appId) {
        List<Review> reviews = reviewRepository.findByAppId(appId);
        if (reviews.isEmpty()) {
            return 0.0;
        }
        
        double sum = reviews.stream()
                .mapToInt(Review::getRating)
                .sum();
        
        return sum / reviews.size();
    }
    
    @Override
    public List<AppDTO> searchApps(String query) {
        return appRepository.findByNameContainingIgnoreCaseAndVisibleTrue(query).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<AppDTO> getAppsByCategory(String category) {
        return appRepository.findByCategoriesContainingAndVisibleTrue(category).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<AppDTO> getAppsByRating(Double minRating) {
        return appRepository.findByRatingGreaterThanEqualAndVisibleTrue(minRating).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    // REMOVED DUPLICATE METHODS - These were causing the error
    // The methods below were duplicates with token parameters that are no longer needed
    
    private AppDTO convertToDTO(App app) {
        return new AppDTO(
                app.getId(),
                app.getName(),
                app.getDescription(),
                app.getReleaseDate(),
                app.getVersion(),
                app.getRating(),
                app.getVisible(),
                app.getDownloadCount(),
                app.getOwnerId(),
                app.getCreatedAt(),
                app.getUpdatedAt(),
                app.getCategories()
        );
    }
    
    private ReviewDTO convertToReviewDTO(Review review) {
        return new ReviewDTO(
                review.getId(),
                review.getUserId(),
                review.getApp().getId(),
                review.getRating(),
                review.getComment(),
                review.getCreatedAt(),
                review.getUpdatedAt(),
                null // userName would be fetched from user service
        );
    }
}

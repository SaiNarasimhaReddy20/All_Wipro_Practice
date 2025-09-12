package com.example.service;


import com.example.dto.AppDTO;
import com.example.dto.ReviewDTO;
import com.example.entity.App;
import com.example.entity.Review;

import java.util.List;

public interface OwnerService {
    App createApp(App app);
    AppDTO getAppById(Long id);
    List<AppDTO> getAppsByOwnerId(Long ownerId);
    AppDTO updateApp(Long id, App appDetails);
    void deleteApp(Long id);
    void toggleAppVisibility(Long id, Boolean visible);
    Review addReview(Review review);
    List<ReviewDTO> getAppReviews(Long appId);
    void incrementDownloadCount(Long appId);
    Double calculateAppRating(Long appId);
    List<AppDTO> searchApps(String query);
    List<AppDTO> getAppsByCategory(String category);
    List<AppDTO> getAppsByRating(Double minRating);
}
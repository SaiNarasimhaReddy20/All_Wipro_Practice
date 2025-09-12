package com.example.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.config.FeignConfig;

@FeignClient(
    name = "notification-service", 
    configuration = FeignConfig.class,  // Auto-adds JWT token
    fallback = NotificationServiceFallback.class
)
public interface NotificationServiceClient {
    
    @PostMapping("/api/notifications/app-downloaded")
    void sendAppDownloadedNotification(@RequestParam Long appId); // No token parameter
    
    @PostMapping("/api/notifications/app-updated")
    void sendAppUpdatedNotification(@RequestParam Long appId, @RequestParam String version); // No token parameter
}
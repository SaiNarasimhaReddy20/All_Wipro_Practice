package com.example.client;



import org.springframework.stereotype.Component;

@Component
public class NotificationServiceFallback implements NotificationServiceClient {

    @Override
    public void sendAppDownloadedNotification(Long appId) { // Removed token parameter
        System.out.println("Notification service unavailable. Fallback for app download: " + appId);
    }

    @Override
    public void sendAppUpdatedNotification(Long appId, String version) { // Removed token parameter
        System.out.println("Notification service unavailable. Fallback for app update: " + appId + " v" + version);
    }
}
package com.example.controller;


import com.example.entity.Download;
import com.example.service.DownloadService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/downloads")
public class DownloadController {
    private final DownloadService downloadService;

    public DownloadController(DownloadService downloadService) {
        this.downloadService = downloadService;
    }

    @PostMapping
    public Download saveDownload(@RequestBody Download download) {
        return downloadService.saveDownload(download);
    }

    @GetMapping
    public List<Download> getAllDownloads() {
        return downloadService.getAllDownloads();
    }
}

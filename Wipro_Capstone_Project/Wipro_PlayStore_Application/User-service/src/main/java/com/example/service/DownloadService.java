package com.example.service;



import com.example.entity.Download;
import java.util.List;

public interface DownloadService {
    Download saveDownload(Download download);
    List<Download> getAllDownloads();
}


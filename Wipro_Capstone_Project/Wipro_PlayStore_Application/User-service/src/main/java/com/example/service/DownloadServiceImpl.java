package com.example.service;


import com.example.entity.Download;
import com.example.repository.DownloadRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DownloadServiceImpl implements DownloadService {
    private final DownloadRepository downloadRepository;

    public DownloadServiceImpl(DownloadRepository downloadRepository) {
        this.downloadRepository = downloadRepository;
    }

    @Override
    public Download saveDownload(Download download) {
        return downloadRepository.save(download);
    }

    @Override
    public List<Download> getAllDownloads() {
        return downloadRepository.findAll();
    }
}

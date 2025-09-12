package com.example.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.example.entity.Download;

public interface DownloadRepository extends JpaRepository<Download, Long> {
}


package com.example.football_exhibition.service;

import com.example.football_exhibition.entity.FileMetadata;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileStorageService {
    FileMetadata storeFile(MultipartFile file, String entityType, String entityId, String description);
    Resource loadFileAsResource(String fileName);
    void deleteFile(String fileName);
    List<FileMetadata> getFilesByEntity(String entityType, String entityId);
    boolean isValidFileType(String contentType);
    String generateUniqueFileName(String originalFileName);
}

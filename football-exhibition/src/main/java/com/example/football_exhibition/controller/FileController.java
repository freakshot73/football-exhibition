package com.example.football_exhibition.controller;

import com.example.football_exhibition.entity.FileMetadata;
import com.example.football_exhibition.service.FileStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class FileController {

    private final FileStorageService fileStorageService;

    @PostMapping("/upload")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<FileMetadata> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("entityType") String entityType,
            @RequestParam("entityId") String entityId,
            @RequestParam(value = "description", required = false) String description) {

        if (!fileStorageService.isValidFileType(file.getContentType())) {
            return ResponseEntity.badRequest().build();
        }

        FileMetadata metadata = fileStorageService.storeFile(file, entityType, entityId, description);
        return ResponseEntity.ok(metadata);
    }

    @GetMapping("/download/{fileName}")
    public ResponseEntity<Resource> downloadFile(@PathVariable String fileName) {
        Resource resource = fileStorageService.loadFileAsResource(fileName);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("application/octet-stream"))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
                .body(resource);
    }

    @DeleteMapping("/{fileName}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteFile(@PathVariable String fileName) {
        fileStorageService.deleteFile(fileName);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/entity/{entityType}/{entityId}")
    public ResponseEntity<List<FileMetadata>> getFilesByEntity(
            @PathVariable String entityType,
            @PathVariable String entityId) {
        List<FileMetadata> files = fileStorageService.getFilesByEntity(entityType, entityId);
        return ResponseEntity.ok(files);
    }
}

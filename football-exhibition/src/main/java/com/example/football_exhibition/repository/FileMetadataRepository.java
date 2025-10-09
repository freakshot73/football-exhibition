package com.example.football_exhibition.repository;

import com.example.football_exhibition.entity.FileMetadata;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FileMetadataRepository extends BaseRepository<FileMetadata, String> {
    List<FileMetadata> findByEntityTypeAndEntityId(String entityType, String entityId);
    Page<FileMetadata> findByEntityTypeAndEntityId(String entityType, String entityId, Pageable pageable);
    List<FileMetadata> findByFileType(String fileType);
    Page<FileMetadata> findByFileType(String fileType, Pageable pageable);
    List<FileMetadata> findByPublicFileTrue();
    Page<FileMetadata> findByPublicFileTrue(Pageable pageable);
    @Query("{ 'fileName': { $regex: ?0, $options: 'i' } }")
    Page<FileMetadata> findByFileNameContainingIgnoreCase(String fileName, Pageable pageable);
    @Query("{ 'originalFileName': { $regex: ?0, $options: 'i' } }")
    Page<FileMetadata> findByOriginalFileNameContainingIgnoreCase(String fileName, Pageable pageable);
    @Query("{ 'createdBy': ?0 }")
    List<FileMetadata> findByCreatedBy(String createdBy);
    @Query("{ 'createdBy': ?0 }")
    Page<FileMetadata> findByCreatedBy(String createdBy, Pageable pageable);
    long countByEntityTypeAndEntityId(String entityType, String entityId);
    long countByFileType(String fileType);
    long countByCreatedBy(String createdBy);
}

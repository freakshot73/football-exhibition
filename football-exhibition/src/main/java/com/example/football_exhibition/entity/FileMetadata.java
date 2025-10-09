package com.example.football_exhibition.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "file_metadata")
@Data @EqualsAndHashCode(callSuper = true)
public class FileMetadata extends AuditableEntity {
    @Indexed(name = "filename_idx") private String fileName;
    @Indexed(name = "original_filename_idx") private String originalFileName;
    private String contentType; private Long size; private String filePath; private String fileUrl;
    @Indexed(name = "file_type_idx") private String fileType;
    @Indexed(name = "entity_type_idx") private String entityType;
    @Indexed(name = "entity_id_idx") private String entityId;
    private String description; private String checksum;
    @Indexed(name = "public_file_idx") private boolean publicFile = false;
    private Long downloadCount = 0L; private LocalDateTime lastAccessedDate;
    public void incrementDownloadCount() { this.downloadCount = (this.downloadCount == null ? 0L : this.downloadCount) + 1; this.lastAccessedDate = LocalDateTime.now(); }
    public String getFileExtension() { if (originalFileName == null) return null; int lastDot = originalFileName.lastIndexOf('.'); return lastDot > 0 ? originalFileName.substring(lastDot + 1).toLowerCase() : null; }
    public boolean isImage() { String ext = getFileExtension(); return ext != null && (ext.equals("jpg") || ext.equals("jpeg") || ext.equals("png") || ext.equals("gif") || ext.equals("webp")); }
    public String getFormattedSize() { if (size == null) return "0 B"; String[] units = {"B", "KB", "MB", "GB", "TB"}; int digitGroups = (int) (Math.log10(size) / Math.log10(1024)); return String.format("%.1f %s", size / Math.pow(1024, digitGroups), units[digitGroups]); }
}

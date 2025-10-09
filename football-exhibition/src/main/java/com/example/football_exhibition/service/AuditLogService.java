package com.example.football_exhibition.service;

import com.example.football_exhibition.dto.PagedResponse;
import com.example.football_exhibition.entity.AuditLog;
import org.springframework.data.domain.Sort;

import java.time.LocalDateTime;
import java.util.List;

public interface AuditLogService {
    void logAction(String username, String action, String entityType, String entityId, String description);
    void logSecurityEvent(String username, String action, String ipAddress, String userAgent);
    void logDataModification(String username, String action, String entityType, String entityId, Object oldValue, Object newValue);
    PagedResponse<AuditLog> findAuditLogs(int page, int size, String sortBy, Sort.Direction direction,
                                          String username, String action, String entityType,
                                          LocalDateTime startDate, LocalDateTime endDate);
    List<AuditLog> findSecurityEvents(int limit);
    List<AuditLog> findRecentActivity(String username, int limit);
    void cleanupOldLogs(int retentionDays);
    long getAuditLogCount();
    long getFailedLoginAttempts(String username, LocalDateTime since);
}

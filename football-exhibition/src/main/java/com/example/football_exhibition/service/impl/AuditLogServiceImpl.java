package com.example.football_exhibition.service.impl;

import com.example.football_exhibition.dto.PagedResponse;
import com.example.football_exhibition.entity.AuditLog;
import com.example.football_exhibition.repository.AuditLogRepository;
import com.example.football_exhibition.service.AuditLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditLogServiceImpl implements AuditLogService {

    private final AuditLogRepository auditLogRepository;

    @Override
    public void logAction(String username, String action, String entityType, String entityId, String description) {
        AuditLog log = new AuditLog(username, action, entityType, entityId);
        log.setDescription(description);
        auditLogRepository.save(log);
    }

    @Override
    public void logSecurityEvent(String username, String action, String ipAddress, String userAgent) {
        AuditLog log = new AuditLog(username, action, "USER", null);
        log.setIpAddress(ipAddress);
        log.setUserAgent(userAgent);
        auditLogRepository.save(log);
    }

    @Override
    public void logDataModification(String username, String action, String entityType, String entityId, Object oldValue, Object newValue) {
        AuditLog log = new AuditLog(username, action, entityType, entityId);
        // In a real implementation, you'd serialize the old/new values
        auditLogRepository.save(log);
    }

    @Override
    public PagedResponse<AuditLog> findAuditLogs(int page, int size, String sortBy, Sort.Direction direction,
                                                 String username, String action, String entityType,
                                                 LocalDateTime startDate, LocalDateTime endDate) {
        Pageable pageable = PageRequest.of(page, size, direction, sortBy);
        Page<AuditLog> logPage;

        if (username != null) {
            logPage = auditLogRepository.findByUsername(username, pageable);
        } else if (action != null) {
            logPage = auditLogRepository.findByAction(action, pageable);
        } else if (startDate != null && endDate != null) {
            logPage = auditLogRepository.findByTimestampBetween(startDate, endDate, pageable);
        } else {
            logPage = auditLogRepository.findAll(pageable);
        }

        return PagedResponse.of(logPage.getContent(), page, size, logPage.getTotalElements(), sortBy, direction.name());
    }

    @Override
    public List<AuditLog> findSecurityEvents(int limit) {
        Pageable pageable = PageRequest.of(0, limit);
        return auditLogRepository.findSecurityEvents(pageable).getContent();
    }

    @Override
    public List<AuditLog> findRecentActivity(String username, int limit) {
        Pageable pageable = PageRequest.of(0, limit, Sort.by(Sort.Direction.DESC, "timestamp"));
        return auditLogRepository.findByUsername(username, pageable).getContent();
    }

    @Override
    public void cleanupOldLogs(int retentionDays) {
        LocalDateTime cutoff = LocalDateTime.now().minusDays(retentionDays);
        auditLogRepository.deleteByTimestampBefore(cutoff);
    }

    @Override
    public long getAuditLogCount() {
        return auditLogRepository.count();
    }

    @Override
    public long getFailedLoginAttempts(String username, LocalDateTime since) {
        return auditLogRepository.countByTimestampBetween(since, LocalDateTime.now());
    }
}

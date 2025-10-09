package com.example.football_exhibition.repository;

import com.example.football_exhibition.entity.AuditLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AuditLogRepository extends BaseRepository<AuditLog, String> {
    List<AuditLog> findByUsername(String username);
    Page<AuditLog> findByUsername(String username, Pageable pageable);
    List<AuditLog> findByAction(String action);
    Page<AuditLog> findByAction(String action, Pageable pageable);
    List<AuditLog> findByEntityTypeAndEntityId(String entityType, String entityId);
    Page<AuditLog> findByEntityTypeAndEntityId(String entityType, String entityId, Pageable pageable);
    @Query("{ 'timestamp': { $gte: ?0, $lte: ?1 } }")
    List<AuditLog> findByTimestampBetween(LocalDateTime start, LocalDateTime end);
    @Query("{ 'timestamp': { $gte: ?0, $lte: ?1 } }")
    Page<AuditLog> findByTimestampBetween(LocalDateTime start, LocalDateTime end, Pageable pageable);
    @Query("{ 'ipAddress': ?0 }")
    List<AuditLog> findByIpAddress(String ipAddress);
    @Query("{ 'ipAddress': ?0 }")
    Page<AuditLog> findByIpAddress(String ipAddress, Pageable pageable);
    @Query("{ 'success': ?0 }")
    List<AuditLog> findBySuccess(boolean success);
    @Query("{ 'success': ?0 }")
    Page<AuditLog> findBySuccess(boolean success, Pageable pageable);
    @Query("{ 'action': { $in: ['LOGIN', 'LOGOUT', 'LOGIN_FAILED', 'ACCOUNT_LOCKED', 'PASSWORD_CHANGED', 'UNAUTHORIZED_ACCESS'] } }")
    List<AuditLog> findSecurityEvents();
    @Query("{ 'action': { $in: ['LOGIN', 'LOGOUT', 'LOGIN_FAILED', 'ACCOUNT_LOCKED', 'PASSWORD_CHANGED', 'UNAUTHORIZED_ACCESS'] } }")
    Page<AuditLog> findSecurityEvents(Pageable pageable);
    @Query("{ 'action': { $in: ['CREATE', 'UPDATE', 'DELETE'] } }")
    List<AuditLog> findDataModifications();
    @Query("{ 'action': { $in: ['CREATE', 'UPDATE', 'DELETE'] } }")
    Page<AuditLog> findDataModifications(Pageable pageable);
    long countByUsername(String username);
    long countByAction(String action);
    long countByEntityType(String entityType);
    long countBySuccessFalse();
    @Query(value = "{ 'timestamp': { $gte: ?0, $lte: ?1 } }", count = true)
    long countByTimestampBetween(LocalDateTime start, LocalDateTime end);
    void deleteByTimestampBefore(LocalDateTime cutoff);
}

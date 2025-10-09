package com.example.football_exhibition.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Map;

@Document(collection = "audit_logs")
@Data
@EqualsAndHashCode(callSuper = true)
@CompoundIndexes({
        @CompoundIndex(name = "user_action_idx", def = "{'username': 1, 'action': 1}"),
        @CompoundIndex(name = "entity_action_idx", def = "{'entityType': 1, 'entityId': 1, 'action': 1}"),
        @CompoundIndex(name = "timestamp_action_idx", def = "{'timestamp': -1, 'action': 1}")
})
public class AuditLog extends Identifiable {
    @Indexed(name = "timestamp_idx", expireAfterSeconds = 7776000) private LocalDateTime timestamp;
    @Indexed(name = "username_audit_idx") private String username;
    @Indexed(name = "action_idx") private String action;
    @Indexed(name = "entity_type_audit_idx") private String entityType;
    @Indexed(name = "entity_id_audit_idx") private String entityId;
    private String entityName, description, ipAddress, userAgent, httpMethod, endpoint, requestId, errorMessage, sessionId;
    private Map<String, Object> oldValues, newValues;
    @Indexed(name = "success_idx") private boolean success = true; private Long durationMs;
    public AuditLog() { this.timestamp = LocalDateTime.now(); }
    public AuditLog(String username, String action, String entityType, String entityId) { this(); this.username = username; this.action = action; this.entityType = entityType; this.entityId = entityId; }
    public boolean isSecurityEvent() { return "LOGIN".equals(action) || "LOGOUT".equals(action) || "LOGIN_FAILED".equals(action) || "ACCOUNT_LOCKED".equals(action); }
    public String getFormattedDuration() { if (durationMs == null) return "N/A"; if (durationMs < 1000) return durationMs + "ms"; return String.format("%.2fs", durationMs / 1000.0); }
}

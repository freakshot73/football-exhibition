package com.example.football_exhibition.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "users")
@Data @EqualsAndHashCode(callSuper = true)
@CompoundIndex(name = "username_role_idx", def = "{'username': 1, 'role': 1}")
public class User extends AuditableEntity {
    @NotBlank @Indexed(unique = true, name = "username_unique_idx") private String username;
    @NotBlank private String password;
    @Indexed(name = "user_role_idx") private String role = "USER";
    @Indexed(name = "account_locked_idx") private boolean accountNonLocked = true;
    @Indexed(name = "account_enabled_idx") private boolean enabled = true;
    private int failedAttempts = 0;
    @Indexed(name = "lock_time_idx") private LocalDateTime lockTime;

    private List<String> passwordHistory = new ArrayList<>();
    private LocalDateTime lastLoginDate; private String lastLoginIp;
    private String email; private boolean emailVerified = false;
    private String firstName; private String lastName;
    public String getFullName() { return firstName != null && lastName != null ? firstName + " " + lastName : username; }
    public boolean isAdmin() { return "ADMIN".equals(role); }
    public boolean isUser() { return "USER".equals(role); }
    public void incrementFailedAttempts() { this.failedAttempts++; }
    public void resetFailedAttempts() { this.failedAttempts = 0; this.lockTime = null; }
    public void lockAccount() { this.accountNonLocked = false; this.lockTime = LocalDateTime.now(); }
    public void unlockAccount() { this.accountNonLocked = true; this.lockTime = null; this.failedAttempts = 0; }
    public boolean isLockTimeExpired(long lockDurationHours) {
        if (lockTime == null) return true;
        return LocalDateTime.now().isAfter(lockTime.plusHours(lockDurationHours));
    }
}

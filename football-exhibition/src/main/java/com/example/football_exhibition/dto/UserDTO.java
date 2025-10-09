package com.example.football_exhibition.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserDTO {
    private String id, username, role;
    private boolean accountNonLocked, enabled, admin, user;
    private int failedAttempts;
    private String email; private boolean emailVerified;
    private String firstName, lastName, fullName;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss") private LocalDateTime lastLoginDate, createdDate, lastModifiedDate;
    private String lastLoginIp, createdBy, lastModifiedBy;
}

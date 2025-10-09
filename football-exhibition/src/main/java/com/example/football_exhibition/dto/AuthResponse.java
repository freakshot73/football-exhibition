package com.example.football_exhibition.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data @NoArgsConstructor @AllArgsConstructor
public class AuthResponse {
    private String id, username, role;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss") private LocalDateTime timestamp;
    public AuthResponse(String id, String username, String role) {
        this.id = id; this.username = username; this.role = role; this.timestamp = LocalDateTime.now();
    }
}

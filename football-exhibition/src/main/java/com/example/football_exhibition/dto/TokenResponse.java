package com.example.football_exhibition.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data @NoArgsConstructor @AllArgsConstructor
public class TokenResponse {
    private String accessToken, refreshToken, username, role;
    private long expiresIn;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss") private LocalDateTime issuedAt, expiresAt;
    public TokenResponse(String accessToken, String refreshToken, String username, String role, long expiresIn) {
        this.accessToken = accessToken; this.refreshToken = refreshToken; this.username = username;
        this.role = role; this.expiresIn = expiresIn; this.issuedAt = LocalDateTime.now(); this.expiresAt = this.issuedAt.plusSeconds(expiresIn);
    }
}

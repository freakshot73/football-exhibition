package com.example.football_exhibition.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "blacklisted_tokens")
@Data
@EqualsAndHashCode(callSuper = true)
public class BlacklistedToken extends Identifiable {

    @Indexed(unique = true, name = "token_unique_idx")
    private String token;

    @Indexed(name = "username_idx")
    private String username;

    @Indexed(name = "created_at_idx", expireAfterSeconds = 86400) // 1 day
    private LocalDateTime createdAt;

    private String reason;
    private String ipAddress;
    private String userAgent;

    public BlacklistedToken() {
        this.createdAt = LocalDateTime.now();
    }

    public BlacklistedToken(String token, String username, String reason) {
        this();
        this.token = token;
        this.username = username;
        this.reason = reason;
    }
}

package com.example.football_exhibition.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "refresh_tokens")
@Data @EqualsAndHashCode(callSuper = true)
public class RefreshToken extends Identifiable {
    @Indexed(unique = true, name = "token_unique_idx") private String token;
    @Indexed(name = "username_idx") private String username;
    @Indexed(name = "expiration_date_idx", expireAfterSeconds = 0) private LocalDateTime expirationDate;
    @Indexed(name = "created_at_idx") private LocalDateTime createdAt;
    private String userAgent; private String ipAddress;
    public boolean isExpired() { return LocalDateTime.now().isAfter(expirationDate); }
}

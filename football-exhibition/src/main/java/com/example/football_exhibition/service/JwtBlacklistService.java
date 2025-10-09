package com.example.football_exhibition.service;

public interface JwtBlacklistService {
    void blacklistToken(String token, String username, String reason);
    boolean isTokenBlacklisted(String token);
    void cleanupExpiredTokens();
    long getBlacklistedTokenCount();
    long getBlacklistedTokenCountByUser(String username);
}

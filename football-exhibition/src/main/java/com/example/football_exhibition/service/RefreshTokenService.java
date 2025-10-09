package com.example.football_exhibition.service;

import com.example.football_exhibition.entity.RefreshToken;

import java.util.Optional;

public interface RefreshTokenService {
    RefreshToken createRefreshToken(String username, String userAgent, String ipAddress);
    Optional<RefreshToken> findByToken(String token);
    RefreshToken verifyExpiration(RefreshToken token);
    void deleteByToken(String token);
    void deleteByUsername(String username);
    void deleteExpiredTokens();
    long getTokenCountByUser(String username);
}

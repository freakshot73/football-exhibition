package com.example.football_exhibition.service.impl;

import com.example.football_exhibition.entity.BlacklistedToken;
import com.example.football_exhibition.repository.BlacklistedTokenRepository;
import com.example.football_exhibition.service.JwtBlacklistService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class JwtBlacklistServiceImpl implements JwtBlacklistService {

    private final BlacklistedTokenRepository blacklistedTokenRepository;

    @Override
    public void blacklistToken(String token, String username, String reason) {
        BlacklistedToken blacklistedToken = new BlacklistedToken(token, username, reason);
        blacklistedTokenRepository.save(blacklistedToken);
    }

    @Override
    public boolean isTokenBlacklisted(String token) {
        return blacklistedTokenRepository.existsByToken(token);
    }

    @Override
    public void cleanupExpiredTokens() {
        LocalDateTime cutoff = LocalDateTime.now().minusDays(1);
        blacklistedTokenRepository.deleteByCreatedAtBefore(cutoff);
    }

    @Override
    public long getBlacklistedTokenCount() {
        return blacklistedTokenRepository.count();
    }

    @Override
    public long getBlacklistedTokenCountByUser(String username) {
        return blacklistedTokenRepository.countByUsername(username);
    }
}

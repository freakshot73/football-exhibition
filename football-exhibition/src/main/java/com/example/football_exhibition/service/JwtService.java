package com.example.football_exhibition.service;

import com.example.football_exhibition.dto.TokenResponse;
import com.example.football_exhibition.entity.User;
import io.jsonwebtoken.Claims;

public interface JwtService {
    String generateAccessToken(User user);
    String generateRefreshToken(User user);
    TokenResponse generateTokens(User user);
    boolean validateToken(String token);
    boolean validateToken(String token, User user);
    String getUsernameFromToken(String token);
    Claims getClaimsFromToken(String token);
    boolean isTokenExpired(String token);
    long getExpirationTimeFromToken(String token);
    String refreshAccessToken(String refreshToken);
    void invalidateToken(String token);
    void invalidateAllUserTokens(String username);
}

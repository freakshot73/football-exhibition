package com.example.football_exhibition.repository;

import com.example.football_exhibition.entity.RefreshToken;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends BaseRepository<RefreshToken, String> {
    Optional<RefreshToken> findByToken(String token);
    List<RefreshToken> findByUsername(String username);
    void deleteByToken(String token);
    void deleteByUsername(String username);
    @Query("{ 'expirationDate': { $lt: ?0 } }")
    List<RefreshToken> findExpiredTokens(LocalDateTime now);
    @Query("{ 'username': ?0, 'expirationDate': { $gte: ?1 } }")
    List<RefreshToken> findValidTokensByUsername(String username, LocalDateTime now);
    long countByUsername(String username);
    void deleteByExpirationDateBefore(LocalDateTime cutoff);
}

package com.example.football_exhibition.repository;

import com.example.football_exhibition.entity.BlacklistedToken;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BlacklistedTokenRepository extends BaseRepository<BlacklistedToken, String> {
    boolean existsByToken(String token);
    List<BlacklistedToken> findByUsername(String username);
    List<BlacklistedToken> findByReason(String reason);
    @Query("{ 'createdAt': { $lt: ?0 } }")
    List<BlacklistedToken> findOldTokens(LocalDateTime cutoff);
    void deleteByCreatedAtBefore(LocalDateTime cutoff);
    long countByUsername(String username);
    long countByReason(String reason);
}

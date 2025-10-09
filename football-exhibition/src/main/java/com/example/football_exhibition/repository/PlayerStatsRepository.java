package com.example.football_exhibition.repository;

import com.example.football_exhibition.entity.PlayerStats;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlayerStatsRepository extends MongoRepository<PlayerStats, String> {
    // You can add custom query methods if required, e.g.:
    // List<PlayerStats> findByPlayerId(String playerId);
}

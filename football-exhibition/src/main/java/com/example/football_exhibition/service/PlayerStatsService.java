package com.example.football_exhibition.service;

import com.example.football_exhibition.dto.PlayerStatsDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface PlayerStatsService {
    PlayerStatsDTO create(PlayerStatsDTO dto);
    Optional<PlayerStatsDTO> findById(String id);
    PlayerStatsDTO getById(String id);
    List<PlayerStatsDTO> findAll();
    Page<PlayerStatsDTO> findAll(Pageable pageable);
    PlayerStatsDTO update(String id, PlayerStatsDTO dto);
    void deleteById(String id);

    Object getPlayerPerformanceMetrics(String playerId);
}

package com.example.football_exhibition.service.impl;

import com.example.football_exhibition.dto.PlayerStatsDTO;
import com.example.football_exhibition.entity.PlayerStats;
import com.example.football_exhibition.mapper.PlayerStatsMapper;
import com.example.football_exhibition.repository.PlayerStatsRepository;
import com.example.football_exhibition.service.PlayerStatsService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PlayerStatsServiceImpl implements PlayerStatsService {

    private final PlayerStatsRepository playerStatsRepository;
    private final PlayerStatsMapper playerStatsMapper;

    @Override
    public PlayerStatsDTO create(PlayerStatsDTO dto) {
        PlayerStats stats = playerStatsMapper.toEntity(dto);
        playerStatsRepository.save(stats);
        return playerStatsMapper.toDto(stats);
    }

    @Override
    public Optional<PlayerStatsDTO> findById(String id) {
        return playerStatsRepository.findById(id).map(playerStatsMapper::toDto);
    }

    @Override
    public PlayerStatsDTO getById(String id) {
        return playerStatsMapper.toDto(playerStatsRepository.findById(id).orElseThrow());
    }

    @Override
    public List<PlayerStatsDTO> findAll() {
        return playerStatsRepository.findAll().stream()
                .map(playerStatsMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public Page<PlayerStatsDTO> findAll(Pageable pageable) {
        return playerStatsRepository.findAll(pageable).map(playerStatsMapper::toDto);
    }

    @Override
    public PlayerStatsDTO update(String id, PlayerStatsDTO dto) {
        PlayerStats dbStats = playerStatsRepository.findById(id).orElseThrow();
        dbStats.setGamesPlayed(dto.getGamesPlayed());
        dbStats.setGoals(dto.getGoals());
        dbStats.setAssists(dto.getAssists());
        dbStats.setYellowCards(dto.getYellowCards());
        dbStats.setRedCards(dto.getRedCards());
        dbStats.setRating(dto.getRating());
        playerStatsRepository.save(dbStats);
        return playerStatsMapper.toDto(dbStats);
    }

    @Override
    public void deleteById(String id) {
        playerStatsRepository.deleteById(id);
    }

    @Override
    public Object getPlayerPerformanceMetrics(String playerId) {
        return null;
    }
}

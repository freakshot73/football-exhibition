package com.example.football_exhibition.service;

import com.example.football_exhibition.dto.PlayerDTO;
import com.example.football_exhibition.dto.PlayerRequest;
import com.example.football_exhibition.dto.PlayerStatsDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface PlayerService {
    PlayerDTO createPlayer(PlayerRequest request);
    PlayerDTO updatePlayer(String id, PlayerRequest request);
    void softDelete(String id);
    List<PlayerDTO> findAll();
    PlayerDTO getById(String id);
    Optional<PlayerDTO> findById(String id);
    Page<PlayerDTO> findPlayersWithPagination(int page, int size, String sortBy, org.springframework.data.domain.Sort.Direction direction, String search, String teamName, String positionName, String nationality, String status);
    List<PlayerDTO> findByTeamName(String teamName);
    List<PlayerDTO> findByPositionName(String positionName);
    List<PlayerDTO> findByNationality(String nationality);
    List<PlayerDTO> findExpiredContracts();
    List<PlayerDTO> findContractsExpiringSoon(int days);
    List<PlayerDTO> findTopPerformers(int topN);

    PlayerStatsDTO getPlayerStats(String playerId);
    Object getPlayerStatsAsync(String playerId);
    PlayerStatsDTO updatePlayerStats(String playerId, PlayerStatsDTO dto);

    long countByStatus(String status);
    long countByNationality(String nationality);
}

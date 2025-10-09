package com.example.football_exhibition.service.impl;

import com.example.football_exhibition.dto.*;
import com.example.football_exhibition.entity.Player;
import com.example.football_exhibition.mapper.PlayerMapper;
import com.example.football_exhibition.repository.PlayerRepository;
import com.example.football_exhibition.service.PlayerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PlayerServiceImpl implements PlayerService {

    private final PlayerRepository playerRepository;
    private final PlayerMapper playerMapper;

    @Override
    public PagedResponse<PlayerDTO> findPlayersWithPagination(int page, int size, String sortBy, Sort.Direction direction, String search, String teamName, String positionName, String nationality, String status) {
        PageRequest pageable = PageRequest.of(page, size, direction, sortBy);

        // Replace with your real filtering logic below if needed!
        Page<Player> playerPage = playerRepository.findAll(pageable);

        List<PlayerDTO> dtos = playerPage.getContent().stream().map(playerMapper::toDto).toList();
        return PagedResponse.of(
                dtos,
                playerPage.getNumber(),
                playerPage.getSize(),
                playerPage.getTotalElements(),
                sortBy,
                direction.name()
        );
    }

    // --- other methods ---
    @Override public PlayerDTO createPlayer(PlayerRequest request) { return null; }
    @Override public PlayerDTO updatePlayer(String id, PlayerRequest request) { return null; }
    @Override public void softDelete(String id) {}
    @Override public List<PlayerDTO> findAll() { return List.of(); }
    @Override public List<PlayerDTO> findByTeamName(String teamName) { return List.of(); }
    @Override public List<PlayerDTO> findByPositionName(String positionName) { return List.of(); }
    @Override public List<PlayerDTO> findByNationality(String nationality) { return List.of(); }
    @Override public List<PlayerDTO> findExpiredContracts() { return List.of(); }
    @Override public List<PlayerDTO> findContractsExpiringSoon(int days) { return List.of(); }
    @Override public List<PlayerDTO> findTopPerformers(int topN) { return List.of(); }
    @Override public PlayerStatsDTO getPlayerStats(String playerId) { return null; }
    @Override public Object getPlayerStatsAsync(String playerId) { return null; }
    @Override public PlayerStatsDTO updatePlayerStats(String playerId, PlayerStatsDTO dto) { return null; }
    @Override public PlayerDTO getById(String id) { return null; }
    @Override public Optional<PlayerDTO> findById(String id) { return Optional.empty(); }
    @Override public long countByStatus(String status) { return 0; }
    @Override public long countByNationality(String nationality) { return 0; }
}

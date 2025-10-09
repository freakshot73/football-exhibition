package com.example.football_exhibition.controller;

import com.example.football_exhibition.dto.*;
import com.example.football_exhibition.service.PlayerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/players")
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService playerService;

    @GetMapping
    public ResponseEntity<PagedResponse<PlayerDTO>> getAllPlayers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDirection,
            @RequestParam(required = false) String teamName,
            @RequestParam(required = false) String positionName,
            @RequestParam(required = false) String nationality,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String search) {

        Sort.Direction direction = Sort.Direction.fromString(sortDirection);
        PagedResponse<PlayerDTO> players = playerService.findPlayersWithPagination(
                page, size, sortBy, direction, teamName, positionName, nationality, status, search);
        return ResponseEntity.ok(players);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlayerDTO> getPlayer(@PathVariable String id) {
        return playerService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PlayerDTO> createPlayer(@Valid @RequestBody PlayerRequest request) {
        PlayerDTO player = playerService.createPlayer(request);
        return ResponseEntity.ok(player);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PlayerDTO> updatePlayer(@PathVariable String id,
                                                  @Valid @RequestBody PlayerRequest request) {
        PlayerDTO player = playerService.updatePlayer(id, request);
        return ResponseEntity.ok(player);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletePlayer(@PathVariable String id) {
        playerService.softDelete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/team/{teamName}")
    public ResponseEntity<List<PlayerDTO>> getPlayersByTeam(@PathVariable String teamName) {
        List<PlayerDTO> players = playerService.findByTeamName(teamName);
        return ResponseEntity.ok(players);
    }

    @GetMapping("/position/{positionName}")
    public ResponseEntity<List<PlayerDTO>> getPlayersByPosition(@PathVariable String positionName) {
        List<PlayerDTO> players = playerService.findByPositionName(positionName);
        return ResponseEntity.ok(players);
    }

    @GetMapping("/nationality/{nationality}")
    public ResponseEntity<List<PlayerDTO>> getPlayersByNationality(@PathVariable String nationality) {
        List<PlayerDTO> players = playerService.findByNationality(nationality);
        return ResponseEntity.ok(players);
    }

    @GetMapping("/{id}/stats")
    public ResponseEntity<PlayerStatsDTO> getPlayerStats(@PathVariable String id) {
        PlayerStatsDTO stats = playerService.getPlayerStats(id);
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/{id}/stats-async")
    public CompletableFuture<ResponseEntity<PlayerStatsDTO>> getPlayerStatsAsync(@PathVariable String id) {
        return playerService.getPlayerStatsAsync(id)
                .thenApply(ResponseEntity::ok);
    }

    @PutMapping("/{id}/stats")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> updatePlayerStats(@PathVariable String id,
                                                  @Valid @RequestBody PlayerStatsDTO stats) {
        playerService.updatePlayerStats(id, stats);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/contracts/expired")
    public ResponseEntity<List<PlayerDTO>> getPlayersWithExpiredContracts() {
        List<PlayerDTO> players = playerService.findExpiredContracts();
        return ResponseEntity.ok(players);
    }

    @GetMapping("/contracts/expiring")
    public ResponseEntity<List<PlayerDTO>> getPlayersWithExpiringContracts(
            @RequestParam(defaultValue = "3") int months) {
        List<PlayerDTO> players = playerService.findContractsExpiringSoon(months);
        return ResponseEntity.ok(players);
    }

    @GetMapping("/top-performers")
    public ResponseEntity<List<PlayerDTO>> getTopPerformers(@RequestParam(defaultValue = "10") int limit) {
        List<PlayerDTO> players = playerService.findTopPerformers(limit);
        return ResponseEntity.ok(players);
    }
}

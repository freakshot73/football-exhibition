package com.example.football_exhibition.controller;

import com.example.football_exhibition.dto.PagedResponse;
import com.example.football_exhibition.dto.TeamDTO;
import com.example.football_exhibition.dto.TeamRequest;
import com.example.football_exhibition.service.TeamService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teamService;

    @GetMapping
    public ResponseEntity<PagedResponse<TeamDTO>> getAllTeams(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDirection,
            @RequestParam(required = false) String country,
            @RequestParam(required = false) String league,
            @RequestParam(required = false) String search) {

        Sort.Direction direction = Sort.Direction.fromString(sortDirection);
        PagedResponse<TeamDTO> teams = teamService.findTeamsWithPagination(
                page, size, sortBy, direction, country, league, search);
        return ResponseEntity.ok(teams);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeamDTO> getTeam(@PathVariable String id) {
        return teamService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TeamDTO> createTeam(@Valid @RequestBody TeamRequest request) {
        TeamDTO team = teamService.createTeam(request);
        return ResponseEntity.ok(team);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TeamDTO> updateTeam(@PathVariable String id,
                                              @Valid @RequestBody TeamRequest request) {
        TeamDTO team = teamService.updateTeam(id, request);
        return ResponseEntity.ok(team);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteTeam(@PathVariable String id) {
        teamService.softDelete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/country/{country}")
    public ResponseEntity<List<TeamDTO>> getTeamsByCountry(@PathVariable String country) {
        List<TeamDTO> teams = teamService.findByCountry(country);
        return ResponseEntity.ok(teams);
    }

    @GetMapping("/league/{league}")
    public ResponseEntity<List<TeamDTO>> getTeamsByLeague(@PathVariable String league) {
        List<TeamDTO> teams = teamService.findByLeague(league);
        return ResponseEntity.ok(teams);
    }

    @GetMapping("/top-teams")
    public ResponseEntity<List<TeamDTO>> getTeamsWithMostPlayers(@RequestParam(defaultValue = "10") int limit) {
        List<TeamDTO> teams = teamService.findTeamsWithMostPlayers(limit);
        return ResponseEntity.ok(teams);
    }
}

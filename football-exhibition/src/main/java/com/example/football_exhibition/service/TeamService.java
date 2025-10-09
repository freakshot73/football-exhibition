package com.example.football_exhibition.service;

import com.example.football_exhibition.dto.TeamDTO;
import com.example.football_exhibition.dto.TeamRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;

public interface TeamService {
    TeamDTO createTeam(TeamRequest request);
    TeamDTO updateTeam(String id, TeamRequest request);
    void softDelete(String id);
    TeamDTO getById(String id);
    Optional<TeamDTO> findById(String id);

    List<TeamDTO> findAll();
    Page<TeamDTO> findTeamsWithPagination(int page, int size, String sortBy, Sort.Direction direction, String search, String country, String league);

    List<TeamDTO> findByCountry(String country);
    List<TeamDTO> findByLeague(String league);

    List<TeamDTO> findTeamsWithMostPlayers(int topN);

    long countByLeague(String league);
    long countByCountry(String country);
}

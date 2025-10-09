package com.example.football_exhibition.service.impl;

import com.example.football_exhibition.dto.*;
import com.example.football_exhibition.entity.Team;
import com.example.football_exhibition.mapper.TeamMapper;
import com.example.football_exhibition.repository.TeamRepository;
import com.example.football_exhibition.service.TeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TeamServiceImpl implements TeamService {

    private final TeamRepository teamRepository;
    private final TeamMapper teamMapper;

    @Override
    public PagedResponse<TeamDTO> findTeamsWithPagination(int page, int size, String sortBy, Sort.Direction direction, String search, String country, String league) {
        PageRequest pageable = PageRequest.of(page, size, direction, sortBy);

        Page<Team> teamPage = teamRepository.findAll(pageable); // add filtering here if needed
        List<TeamDTO> dtos = teamPage.getContent().stream().map(teamMapper::toDto).toList();
        return PagedResponse.of(
                dtos,
                teamPage.getNumber(),
                teamPage.getSize(),
                teamPage.getTotalElements(),
                sortBy,
                direction.name()
        );
    }

    @Override public TeamDTO createTeam(TeamRequest request) { return null; }
    @Override public TeamDTO updateTeam(String id, TeamRequest request) { return null; }
    @Override public void softDelete(String id) {}
    @Override public TeamDTO getById(String id) { return null; }
    @Override public Optional<TeamDTO> findById(String id) { return Optional.empty(); }
    @Override public List<TeamDTO> findAll() { return List.of(); }
    @Override public List<TeamDTO> findByCountry(String country) { return List.of(); }
    @Override public List<TeamDTO> findByLeague(String league) { return List.of(); }
    @Override public List<TeamDTO> findTeamsWithMostPlayers(int topN) { return List.of(); }
    @Override public long countByLeague(String league) { return 0; }
    @Override public long countByCountry(String country) { return 0; }
}

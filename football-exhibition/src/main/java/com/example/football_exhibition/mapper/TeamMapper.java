package com.example.football_exhibition.mapper;

import com.example.football_exhibition.dto.TeamDTO;
import com.example.football_exhibition.dto.TeamRequest;
import com.example.football_exhibition.entity.Team;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface TeamMapper {

    TeamDTO toDto(Team team);

    Team toEntity(TeamDTO dto);

    Team toEntity(TeamRequest req);

    TeamDTO toDto(TeamRequest req);
}

package com.example.football_exhibition.mapper;

import com.example.football_exhibition.dto.PlayerStatsDTO;
import com.example.football_exhibition.entity.PlayerStats;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface PlayerStatsMapper {

    PlayerStatsDTO toDto(PlayerStats stats);

    PlayerStats toEntity(PlayerStatsDTO dto);
}

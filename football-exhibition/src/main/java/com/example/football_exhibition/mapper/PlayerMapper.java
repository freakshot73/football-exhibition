package com.example.football_exhibition.mapper;

import com.example.football_exhibition.dto.PlayerDTO;
import com.example.football_exhibition.dto.PlayerRequest;
import com.example.football_exhibition.entity.Player;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface PlayerMapper {

    PlayerDTO toDto(Player player);

    Player toEntity(PlayerDTO dto);

    Player toEntity(PlayerRequest req);

    PlayerDTO toDto(PlayerRequest req);
}

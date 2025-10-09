package com.example.football_exhibition.mapper;

import com.example.football_exhibition.dto.PositionDTO;
import com.example.football_exhibition.dto.PositionRequest;
import com.example.football_exhibition.entity.Position;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface PositionMapper {

    PositionDTO toDto(Position position);

    Position toEntity(PositionDTO dto);

    Position toEntity(PositionRequest req);

    PositionDTO toDto(PositionRequest req);
}

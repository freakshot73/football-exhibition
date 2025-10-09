package com.example.football_exhibition.mapper;

import com.example.football_exhibition.dto.PositionDTO;
import com.example.football_exhibition.dto.PositionRequest;
import com.example.football_exhibition.entity.Position;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-09T11:29:42+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class PositionMapperImpl implements PositionMapper {

    @Override
    public PositionDTO toDto(Position position) {
        if ( position == null ) {
            return null;
        }

        PositionDTO positionDTO = new PositionDTO();

        positionDTO.setId( position.getId() );
        positionDTO.setName( position.getName() );
        positionDTO.setAbbreviation( position.getAbbreviation() );
        positionDTO.setCategory( position.getCategory() );
        positionDTO.setDescription( position.getDescription() );
        positionDTO.setFormation( position.getFormation() );
        positionDTO.setSortOrder( position.getSortOrder() );
        positionDTO.setPlayersCount( position.getPlayersCount() );
        positionDTO.setCreatedDate( position.getCreatedDate() );
        positionDTO.setLastModifiedDate( position.getLastModifiedDate() );
        positionDTO.setCreatedBy( position.getCreatedBy() );
        positionDTO.setLastModifiedBy( position.getLastModifiedBy() );
        positionDTO.setGoalkeeper( position.isGoalkeeper() );
        positionDTO.setDefender( position.isDefender() );
        positionDTO.setMidfielder( position.isMidfielder() );
        positionDTO.setForward( position.isForward() );

        return positionDTO;
    }

    @Override
    public Position toEntity(PositionDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Position position = new Position();

        position.setId( dto.getId() );
        position.setCreatedDate( dto.getCreatedDate() );
        position.setLastModifiedDate( dto.getLastModifiedDate() );
        position.setCreatedBy( dto.getCreatedBy() );
        position.setLastModifiedBy( dto.getLastModifiedBy() );
        position.setName( dto.getName() );
        position.setAbbreviation( dto.getAbbreviation() );
        position.setCategory( dto.getCategory() );
        position.setDescription( dto.getDescription() );
        position.setSortOrder( dto.getSortOrder() );
        position.setFormation( dto.getFormation() );
        position.setPlayersCount( dto.getPlayersCount() );

        return position;
    }

    @Override
    public Position toEntity(PositionRequest req) {
        if ( req == null ) {
            return null;
        }

        Position position = new Position();

        position.setName( req.getName() );
        position.setAbbreviation( req.getAbbreviation() );
        position.setCategory( req.getCategory() );
        position.setDescription( req.getDescription() );
        position.setSortOrder( req.getSortOrder() );
        position.setFormation( req.getFormation() );

        return position;
    }

    @Override
    public PositionDTO toDto(PositionRequest req) {
        if ( req == null ) {
            return null;
        }

        PositionDTO positionDTO = new PositionDTO();

        positionDTO.setName( req.getName() );
        positionDTO.setAbbreviation( req.getAbbreviation() );
        positionDTO.setCategory( req.getCategory() );
        positionDTO.setDescription( req.getDescription() );
        positionDTO.setFormation( req.getFormation() );
        positionDTO.setSortOrder( req.getSortOrder() );

        return positionDTO;
    }
}

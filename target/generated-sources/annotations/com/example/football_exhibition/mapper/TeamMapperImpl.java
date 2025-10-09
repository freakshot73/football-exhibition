package com.example.football_exhibition.mapper;

import com.example.football_exhibition.dto.TeamDTO;
import com.example.football_exhibition.dto.TeamRequest;
import com.example.football_exhibition.entity.Team;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-09T11:57:03+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class TeamMapperImpl implements TeamMapper {

    @Override
    public TeamDTO toDto(Team team) {
        if ( team == null ) {
            return null;
        }

        TeamDTO teamDTO = new TeamDTO();

        teamDTO.setId( team.getId() );
        teamDTO.setName( team.getName() );
        teamDTO.setCountry( team.getCountry() );
        teamDTO.setCity( team.getCity() );
        teamDTO.setStadium( team.getStadium() );
        teamDTO.setFoundedYear( team.getFoundedYear() );
        teamDTO.setWebsite( team.getWebsite() );
        teamDTO.setDescription( team.getDescription() );
        teamDTO.setLeague( team.getLeague() );
        teamDTO.setDivision( team.getDivision() );
        teamDTO.setPlayersCount( team.getPlayersCount() );
        teamDTO.setPrimaryColor( team.getPrimaryColor() );
        teamDTO.setSecondaryColor( team.getSecondaryColor() );
        teamDTO.setLogoUrl( team.getLogoUrl() );
        teamDTO.setCreatedDate( team.getCreatedDate() );
        teamDTO.setLastModifiedDate( team.getLastModifiedDate() );
        teamDTO.setCreatedBy( team.getCreatedBy() );
        teamDTO.setLastModifiedBy( team.getLastModifiedBy() );

        return teamDTO;
    }

    @Override
    public Team toEntity(TeamDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Team team = new Team();

        team.setId( dto.getId() );
        team.setCreatedDate( dto.getCreatedDate() );
        team.setLastModifiedDate( dto.getLastModifiedDate() );
        team.setCreatedBy( dto.getCreatedBy() );
        team.setLastModifiedBy( dto.getLastModifiedBy() );
        team.setName( dto.getName() );
        team.setCountry( dto.getCountry() );
        team.setCity( dto.getCity() );
        team.setStadium( dto.getStadium() );
        team.setFoundedYear( dto.getFoundedYear() );
        team.setWebsite( dto.getWebsite() );
        team.setDescription( dto.getDescription() );
        team.setPlayersCount( dto.getPlayersCount() );
        team.setLeague( dto.getLeague() );
        team.setDivision( dto.getDivision() );
        team.setPrimaryColor( dto.getPrimaryColor() );
        team.setSecondaryColor( dto.getSecondaryColor() );
        team.setLogoUrl( dto.getLogoUrl() );

        return team;
    }

    @Override
    public Team toEntity(TeamRequest req) {
        if ( req == null ) {
            return null;
        }

        Team team = new Team();

        team.setName( req.getName() );
        team.setCountry( req.getCountry() );
        team.setCity( req.getCity() );
        team.setStadium( req.getStadium() );
        team.setFoundedYear( req.getFoundedYear() );
        team.setWebsite( req.getWebsite() );
        team.setDescription( req.getDescription() );
        team.setLeague( req.getLeague() );
        team.setDivision( req.getDivision() );
        team.setPrimaryColor( req.getPrimaryColor() );
        team.setSecondaryColor( req.getSecondaryColor() );

        return team;
    }

    @Override
    public TeamDTO toDto(TeamRequest req) {
        if ( req == null ) {
            return null;
        }

        TeamDTO teamDTO = new TeamDTO();

        teamDTO.setName( req.getName() );
        teamDTO.setCountry( req.getCountry() );
        teamDTO.setCity( req.getCity() );
        teamDTO.setStadium( req.getStadium() );
        teamDTO.setFoundedYear( req.getFoundedYear() );
        teamDTO.setWebsite( req.getWebsite() );
        teamDTO.setDescription( req.getDescription() );
        teamDTO.setLeague( req.getLeague() );
        teamDTO.setDivision( req.getDivision() );
        teamDTO.setPrimaryColor( req.getPrimaryColor() );
        teamDTO.setSecondaryColor( req.getSecondaryColor() );

        return teamDTO;
    }
}

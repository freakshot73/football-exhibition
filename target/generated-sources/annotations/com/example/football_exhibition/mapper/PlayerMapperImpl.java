package com.example.football_exhibition.mapper;

import com.example.football_exhibition.dto.PlayerDTO;
import com.example.football_exhibition.dto.PlayerRequest;
import com.example.football_exhibition.dto.PositionRequest;
import com.example.football_exhibition.dto.TeamRequest;
import com.example.football_exhibition.entity.Player;
import com.example.football_exhibition.entity.Position;
import com.example.football_exhibition.entity.Team;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-09T11:57:03+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class PlayerMapperImpl implements PlayerMapper {

    @Override
    public PlayerDTO toDto(Player player) {
        if ( player == null ) {
            return null;
        }

        PlayerDTO playerDTO = new PlayerDTO();

        playerDTO.setId( player.getId() );
        playerDTO.setName( player.getName() );
        playerDTO.setTeamName( player.getTeamName() );
        playerDTO.setPositionName( player.getPositionName() );
        playerDTO.setJerseyNumber( player.getJerseyNumber() );
        playerDTO.setDateOfBirth( player.getDateOfBirth() );
        playerDTO.setAge( player.getAge() );
        playerDTO.setNationality( player.getNationality() );
        playerDTO.setHeight( player.getHeight() );
        playerDTO.setWeight( player.getWeight() );
        playerDTO.setPreferredFoot( player.getPreferredFoot() );
        playerDTO.setContractStart( player.getContractStart() );
        playerDTO.setContractEnd( player.getContractEnd() );
        playerDTO.setMarketValue( player.getMarketValue() );
        playerDTO.setPhotoUrl( player.getPhotoUrl() );
        playerDTO.setGamesPlayed( player.getGamesPlayed() );
        playerDTO.setGoals( player.getGoals() );
        playerDTO.setAssists( player.getAssists() );
        playerDTO.setYellowCards( player.getYellowCards() );
        playerDTO.setRedCards( player.getRedCards() );
        playerDTO.setRating( player.getRating() );
        playerDTO.setBiography( player.getBiography() );
        playerDTO.setPreviousClubs( player.getPreviousClubs() );
        playerDTO.setAchievements( player.getAchievements() );
        playerDTO.setStatus( player.getStatus() );
        playerDTO.setGoalsPerGame( player.getGoalsPerGame() );
        playerDTO.setAssistsPerGame( player.getAssistsPerGame() );
        playerDTO.setFullDisplayName( player.getFullDisplayName() );
        playerDTO.setContractExpired( player.isContractExpired() );
        playerDTO.setCreatedDate( player.getCreatedDate() );
        playerDTO.setLastModifiedDate( player.getLastModifiedDate() );
        playerDTO.setCreatedBy( player.getCreatedBy() );
        playerDTO.setLastModifiedBy( player.getLastModifiedBy() );

        return playerDTO;
    }

    @Override
    public Player toEntity(PlayerDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Player player = new Player();

        player.setId( dto.getId() );
        player.setCreatedDate( dto.getCreatedDate() );
        player.setLastModifiedDate( dto.getLastModifiedDate() );
        player.setCreatedBy( dto.getCreatedBy() );
        player.setLastModifiedBy( dto.getLastModifiedBy() );
        player.setName( dto.getName() );
        player.setJerseyNumber( dto.getJerseyNumber() );
        player.setDateOfBirth( dto.getDateOfBirth() );
        player.setNationality( dto.getNationality() );
        player.setHeight( dto.getHeight() );
        player.setWeight( dto.getWeight() );
        player.setPreferredFoot( dto.getPreferredFoot() );
        player.setContractStart( dto.getContractStart() );
        player.setContractEnd( dto.getContractEnd() );
        player.setMarketValue( dto.getMarketValue() );
        player.setPhotoUrl( dto.getPhotoUrl() );
        player.setGamesPlayed( dto.getGamesPlayed() );
        player.setGoals( dto.getGoals() );
        player.setAssists( dto.getAssists() );
        player.setYellowCards( dto.getYellowCards() );
        player.setRedCards( dto.getRedCards() );
        player.setRating( dto.getRating() );
        player.setBiography( dto.getBiography() );
        player.setPreviousClubs( dto.getPreviousClubs() );
        player.setAchievements( dto.getAchievements() );
        player.setStatus( dto.getStatus() );

        return player;
    }

    @Override
    public Player toEntity(PlayerRequest req) {
        if ( req == null ) {
            return null;
        }

        Player player = new Player();

        player.setName( req.getName() );
        player.setTeam( teamRequestToTeam( req.getTeam() ) );
        player.setPosition( positionRequestToPosition( req.getPosition() ) );
        player.setJerseyNumber( req.getJerseyNumber() );
        player.setDateOfBirth( req.getDateOfBirth() );
        player.setNationality( req.getNationality() );
        player.setHeight( req.getHeight() );
        player.setWeight( req.getWeight() );
        player.setPreferredFoot( req.getPreferredFoot() );
        player.setContractStart( req.getContractStart() );
        player.setContractEnd( req.getContractEnd() );
        player.setMarketValue( req.getMarketValue() );
        player.setBiography( req.getBiography() );
        player.setPreviousClubs( req.getPreviousClubs() );
        player.setAchievements( req.getAchievements() );
        player.setStatus( req.getStatus() );

        return player;
    }

    @Override
    public PlayerDTO toDto(PlayerRequest req) {
        if ( req == null ) {
            return null;
        }

        PlayerDTO playerDTO = new PlayerDTO();

        playerDTO.setName( req.getName() );
        playerDTO.setJerseyNumber( req.getJerseyNumber() );
        playerDTO.setDateOfBirth( req.getDateOfBirth() );
        playerDTO.setNationality( req.getNationality() );
        playerDTO.setHeight( req.getHeight() );
        playerDTO.setWeight( req.getWeight() );
        playerDTO.setPreferredFoot( req.getPreferredFoot() );
        playerDTO.setContractStart( req.getContractStart() );
        playerDTO.setContractEnd( req.getContractEnd() );
        playerDTO.setMarketValue( req.getMarketValue() );
        playerDTO.setBiography( req.getBiography() );
        playerDTO.setPreviousClubs( req.getPreviousClubs() );
        playerDTO.setAchievements( req.getAchievements() );
        playerDTO.setStatus( req.getStatus() );

        return playerDTO;
    }

    protected Team teamRequestToTeam(TeamRequest teamRequest) {
        if ( teamRequest == null ) {
            return null;
        }

        Team team = new Team();

        team.setName( teamRequest.getName() );
        team.setCountry( teamRequest.getCountry() );
        team.setCity( teamRequest.getCity() );
        team.setStadium( teamRequest.getStadium() );
        team.setFoundedYear( teamRequest.getFoundedYear() );
        team.setWebsite( teamRequest.getWebsite() );
        team.setDescription( teamRequest.getDescription() );
        team.setLeague( teamRequest.getLeague() );
        team.setDivision( teamRequest.getDivision() );
        team.setPrimaryColor( teamRequest.getPrimaryColor() );
        team.setSecondaryColor( teamRequest.getSecondaryColor() );

        return team;
    }

    protected Position positionRequestToPosition(PositionRequest positionRequest) {
        if ( positionRequest == null ) {
            return null;
        }

        Position position = new Position();

        position.setName( positionRequest.getName() );
        position.setAbbreviation( positionRequest.getAbbreviation() );
        position.setCategory( positionRequest.getCategory() );
        position.setDescription( positionRequest.getDescription() );
        position.setSortOrder( positionRequest.getSortOrder() );
        position.setFormation( positionRequest.getFormation() );

        return position;
    }
}

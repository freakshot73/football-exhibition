package com.example.football_exhibition.mapper;

import com.example.football_exhibition.dto.PlayerStatsDTO;
import com.example.football_exhibition.entity.PlayerStats;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-09T11:29:42+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class PlayerStatsMapperImpl implements PlayerStatsMapper {

    @Override
    public PlayerStatsDTO toDto(PlayerStats stats) {
        if ( stats == null ) {
            return null;
        }

        PlayerStatsDTO playerStatsDTO = new PlayerStatsDTO();

        playerStatsDTO.setPlayerId( stats.getPlayerId() );
        playerStatsDTO.setGamesPlayed( stats.getGamesPlayed() );
        playerStatsDTO.setGoals( stats.getGoals() );
        playerStatsDTO.setAssists( stats.getAssists() );
        playerStatsDTO.setYellowCards( stats.getYellowCards() );
        playerStatsDTO.setRedCards( stats.getRedCards() );
        playerStatsDTO.setRating( stats.getRating() );

        return playerStatsDTO;
    }

    @Override
    public PlayerStats toEntity(PlayerStatsDTO dto) {
        if ( dto == null ) {
            return null;
        }

        PlayerStats.PlayerStatsBuilder playerStats = PlayerStats.builder();

        playerStats.playerId( dto.getPlayerId() );
        if ( dto.getGamesPlayed() != null ) {
            playerStats.gamesPlayed( dto.getGamesPlayed() );
        }
        if ( dto.getGoals() != null ) {
            playerStats.goals( dto.getGoals() );
        }
        if ( dto.getAssists() != null ) {
            playerStats.assists( dto.getAssists() );
        }
        if ( dto.getYellowCards() != null ) {
            playerStats.yellowCards( dto.getYellowCards() );
        }
        if ( dto.getRedCards() != null ) {
            playerStats.redCards( dto.getRedCards() );
        }
        if ( dto.getRating() != null ) {
            playerStats.rating( dto.getRating() );
        }

        return playerStats.build();
    }
}

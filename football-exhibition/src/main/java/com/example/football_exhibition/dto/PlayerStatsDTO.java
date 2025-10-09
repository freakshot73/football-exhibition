package com.example.football_exhibition.dto;

import lombok.Data;

@Data
public class PlayerStatsDTO {
    private String playerId, playerName;
    private Integer gamesPlayed, goals, assists, yellowCards, redCards;
    private Double rating, goalsPerGame, assistsPerGame;
    private Integer totalContributions;
    private String performance;
    public void computeDerivedStats() {
        if (gamesPlayed != null && gamesPlayed > 0) {
            this.goalsPerGame = goals != null ? (double) goals / gamesPlayed : 0.0;
            this.assistsPerGame = assists != null ? (double) assists / gamesPlayed : 0.0;
        }
        this.totalContributions = (goals != null ? goals : 0) + (assists != null ? assists : 0);
        if (rating != null) {
            if (rating >= 8.0) performance = "EXCELLENT";
            else if (rating >= 7.0) performance = "GOOD";
            else if (rating >= 6.0) performance = "AVERAGE";
            else performance = "POOR";
        }
    }
}

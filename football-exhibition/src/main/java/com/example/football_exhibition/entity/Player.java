package com.example.football_exhibition.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.index.TextIndexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.Period;

@Document(collection = "players")
@Data @EqualsAndHashCode(callSuper = true)
@CompoundIndexes({
        @CompoundIndex(name = "team_position_idx", def = "{'team.$id': 1, 'position.$id': 1}"),
        @CompoundIndex(name = "name_team_idx", def = "{'name': 1, 'team.$id': 1}"),
        @CompoundIndex(name = "active_players_idx", def = "{'deleted': 1, 'team.$id': 1}")
})
public class Player extends SoftDeleteEntity {
    @NotBlank @Size(min = 2, max = 100) @Indexed(name = "player_name_idx") @TextIndexed(weight = 3.0f)
    private String name;

    @DBRef @Indexed(name = "player_team_idx")
    private Team team;

    @DBRef @Indexed(name = "player_position_idx")
    private Position position;

    @Min(1) @Max(99) private Integer jerseyNumber;
    private LocalDate dateOfBirth;
    @Size(min = 2, max = 50) private String nationality;
    @Min(120) @Max(250) private Integer height;
    @Min(40) @Max(150) private Double weight;
    private String preferredFoot;
    private LocalDate contractStart; private LocalDate contractEnd; private Double marketValue;
    private String photoUrl; private String photoFileName;

    private Integer gamesPlayed = 0; private Integer goals = 0; private Integer assists = 0;
    private Integer yellowCards = 0; private Integer redCards = 0; private Double rating = 0.0;
    private String biography; private String previousClubs; private String achievements;

    @Indexed(name = "player_status_idx") private String status = "ACTIVE";
    public Integer getAge() { return dateOfBirth == null ? null : Period.between(dateOfBirth, LocalDate.now()).getYears(); }
    public String getTeamName() { return team != null ? team.getName() : null; }
    public String getPositionName() { return position != null ? position.getName() : null; }
    public boolean isContractExpired() { return contractEnd != null && LocalDate.now().isAfter(contractEnd); }
    public boolean isContractExpiringSoon(int months) { return contractEnd != null && LocalDate.now().plusMonths(months).isAfter(contractEnd); }
    public Double getBMI() { if (height == null || weight == null) return null; double heightInMeters = height / 100.0; return weight / (heightInMeters * heightInMeters); }
    public String getFullDisplayName() { StringBuilder sb = new StringBuilder(name); if (jerseyNumber != null) sb.append(" (#").append(jerseyNumber).append(")"); return sb.toString(); }
    public void updateStats(int games, int goals, int assists, int yellowCards, int redCards, double rating) {
        this.gamesPlayed = games; this.goals = goals; this.assists = assists;
        this.yellowCards = yellowCards; this.redCards = redCards; this.rating = rating;
    }
    public Double getGoalsPerGame() { if (gamesPlayed == null || gamesPlayed == 0) return 0.0; return (double) goals / gamesPlayed; }
    public Double getAssistsPerGame() { if (gamesPlayed == null || gamesPlayed == 0) return 0.0; return (double) assists / gamesPlayed; }
}

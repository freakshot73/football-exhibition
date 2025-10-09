package com.example.football_exhibition.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class PlayerDTO {
    private String id;
    private String name;
    private String teamName, teamId;
    private String positionName, positionId;
    private Integer jerseyNumber;
    @JsonFormat(pattern = "yyyy-MM-dd") private LocalDate dateOfBirth;
    private Integer age;
    private String nationality;
    private Integer height;
    private Double weight;
    private String preferredFoot;
    @JsonFormat(pattern = "yyyy-MM-dd") private LocalDate contractStart;
    @JsonFormat(pattern = "yyyy-MM-dd") private LocalDate contractEnd;
    private Double marketValue;
    private String photoUrl;
    private Integer gamesPlayed, goals, assists, yellowCards, redCards;
    private Double rating;
    private String biography, previousClubs, achievements, status;
    private Double bmi, goalsPerGame, assistsPerGame;
    private String fullDisplayName;
    private boolean contractExpired;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") private LocalDateTime createdDate, lastModifiedDate;
    private String createdBy, lastModifiedBy;
}

package com.example.football_exhibition.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "player_stats")
public class PlayerStats {
    @Id
    private String id;
    private String playerId;

    private int gamesPlayed;
    private int goals;
    private int assists;
    private int yellowCards;
    private int redCards;
    private double rating;
}

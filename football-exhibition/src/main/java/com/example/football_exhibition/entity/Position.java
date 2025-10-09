package com.example.football_exhibition.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.index.TextIndexed;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Document(collection = "positions")
@Data @EqualsAndHashCode(callSuper = true)
public class Position extends SoftDeleteEntity {
    @NotBlank @Size(min = 2, max = 50) @Indexed(unique = true, name = "position_name_unique_idx")
    @TextIndexed(weight = 2.0f) private String name;
    private String abbreviation; private String category; private String description;
    private Integer sortOrder = 0; private String formation;
    private Integer playersCount = 0;
    public void incrementPlayersCount() { this.playersCount = (this.playersCount == null ? 0 : this.playersCount) + 1; }
    public void decrementPlayersCount() { this.playersCount = Math.max(0, (this.playersCount == null ? 0 : this.playersCount) - 1); }
    public boolean isGoalkeeper() { return "Goalkeeper".equalsIgnoreCase(category) || "GK".equalsIgnoreCase(abbreviation); }
    public boolean isDefender() { return "Defender".equalsIgnoreCase(category); }
    public boolean isMidfielder() { return "Midfielder".equalsIgnoreCase(category); }
    public boolean isForward() { return "Forward".equalsIgnoreCase(category); }
}

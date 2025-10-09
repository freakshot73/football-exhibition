package com.example.football_exhibition.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.index.TextIndexed;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Document(collection = "teams")
@Data @EqualsAndHashCode(callSuper = true)
public class Team extends SoftDeleteEntity {
    @NotBlank @Size(min = 2, max = 100) @Indexed(unique = true, name = "team_name_unique_idx")
    @TextIndexed(weight = 2.0f) private String name;
    private String country; private String city; private String stadium;
    private Integer foundedYear; private String website; private String description;
    private Integer playersCount = 0; private String league; private String division;
    private String primaryColor; private String secondaryColor;
    private String logoUrl; private String logoFileName;
    public void incrementPlayersCount() { this.playersCount = (this.playersCount == null ? 0 : this.playersCount) + 1; }
    public void decrementPlayersCount() { this.playersCount = Math.max(0, (this.playersCount == null ? 0 : this.playersCount) - 1); }
}

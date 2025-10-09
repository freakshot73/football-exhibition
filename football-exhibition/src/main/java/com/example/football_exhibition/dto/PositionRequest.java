package com.example.football_exhibition.dto;

import lombok.Data;

import jakarta.validation.constraints.*;

@Data
public class PositionRequest {
    @NotBlank @Size(min=2,max=50) private String name;
    @Size(max=10) @Pattern(regexp="^[A-Z]{2,4}$") private String abbreviation;
    @Pattern(regexp="^(Goalkeeper|Defender|Midfielder|Forward)$") private String category;
    @Size(max=500) private String description;
    @Min(0) @Max(100) private Integer sortOrder = 0;
    @Size(max=20) private String formation;
}

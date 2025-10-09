package com.example.football_exhibition.dto;

import lombok.Data;

import jakarta.validation.constraints.*;

@Data
public class TeamRequest {
    @NotBlank @Size(min=2,max=100) private String name;
    @Size(min=2,max=50) private String country, city;
    @Size(max=100) private String stadium;
    @Min(1800) @Max(2030) private Integer foundedYear;
    @Pattern(regexp="^(https?://.+)?$") private String website;
    @Size(max=1000) private String description;
    @Size(max=50) private String league, division;
    @Pattern(regexp="^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})?$") private String primaryColor;
    @Pattern(regexp="^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})?$") private String secondaryColor;
}

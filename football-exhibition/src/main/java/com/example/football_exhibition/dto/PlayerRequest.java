package com.example.football_exhibition.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Data
public class PlayerRequest {
    @NotBlank @Size(min = 2, max = 100) private String name;
    @NotNull private TeamRequest team;
    @NotNull private PositionRequest position;
    @Min(1) @Max(99) private Integer jerseyNumber;
    @JsonFormat(pattern = "yyyy-MM-dd") @Past private LocalDate dateOfBirth;
    @Size(min=2, max=50) private String nationality;
    @Min(120) @Max(250) private Integer height;
    @DecimalMin("40.0") @DecimalMax("150.0") private Double weight;
    @Pattern(regexp="^(Left|Right|Both)$") private String preferredFoot;
    @JsonFormat(pattern = "yyyy-MM-dd") private LocalDate contractStart;
    @JsonFormat(pattern = "yyyy-MM-dd") @Future private LocalDate contractEnd;
    @DecimalMin("0.0") private Double marketValue;
    @Size(max=1000) private String biography;
    @Size(max=500) private String previousClubs, achievements;
    @Pattern(regexp="^(ACTIVE|INJURED|SUSPENDED|TRANSFERRED)$") private String status = "ACTIVE";
}

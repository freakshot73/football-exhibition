package com.example.football_exhibition.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PositionDTO {
    private String id, name, abbreviation, category;
    private String description, formation;
    private Integer sortOrder, playersCount;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss") private LocalDateTime createdDate, lastModifiedDate;
    private String createdBy, lastModifiedBy;
    private boolean goalkeeper, defender, midfielder, forward;
}

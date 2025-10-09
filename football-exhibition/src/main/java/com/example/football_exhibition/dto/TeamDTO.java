package com.example.football_exhibition.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TeamDTO {
    private String id, name, country, city, stadium;
    private Integer foundedYear;
    private String website, description, league, division;
    private Integer playersCount;
    private String primaryColor, secondaryColor, logoUrl;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") private LocalDateTime createdDate, lastModifiedDate;
    private String createdBy, lastModifiedBy;
}

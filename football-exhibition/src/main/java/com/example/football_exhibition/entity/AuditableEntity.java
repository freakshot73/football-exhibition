package com.example.football_exhibition.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;

import java.time.LocalDateTime;

@Data @EqualsAndHashCode(callSuper = true)
public abstract class AuditableEntity extends Identifiable {
    @CreatedDate @Indexed(name = "created_date_idx") private LocalDateTime createdDate;
    @LastModifiedDate @Indexed(name = "modified_date_idx") private LocalDateTime lastModifiedDate;
    @CreatedBy private String createdBy;
    @LastModifiedBy private String lastModifiedBy;
}

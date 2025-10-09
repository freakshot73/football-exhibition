package com.example.football_exhibition.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.data.mongodb.core.index.Indexed;

import java.time.LocalDateTime;

@Data @EqualsAndHashCode(callSuper = true)
public abstract class SoftDeleteEntity extends AuditableEntity {
    @Indexed(name = "deleted_idx") private boolean deleted = false;
    private LocalDateTime deletedDate;
    private String deletedBy;
    public void markDeleted(String deletedBy) {
        this.deleted = true; this.deletedDate = LocalDateTime.now(); this.deletedBy = deletedBy;
    }
    public void restore() { this.deleted = false; this.deletedDate = null; this.deletedBy = null; }
    public boolean isActive() { return !deleted; }
}

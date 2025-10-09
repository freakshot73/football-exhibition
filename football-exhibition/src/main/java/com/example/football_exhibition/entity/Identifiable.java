package com.example.football_exhibition.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Field;

import java.io.Serializable;

@Data
public abstract class Identifiable implements Serializable {
    @Id
    @Field("_id")
    private String id;
    public boolean isNew() { return this.id == null; }
}

package com.example.dms.model;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Status extends BaseEntity {
    @NotBlank (message = "Name cannot be empty")
    private String name;

    public Status() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

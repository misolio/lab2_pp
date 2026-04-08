package com.example.dms.model;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Role extends BaseEntity{

    @NotBlank (message = "Name cannot be empty")
    private String name;

    public Role() {}

    public @NotBlank String getName() { return name; }

    public void setName(@NotBlank String name) { this.name = name; }
}

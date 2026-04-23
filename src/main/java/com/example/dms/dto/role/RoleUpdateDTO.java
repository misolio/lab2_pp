package com.example.dms.dto.role;

import jakarta.validation.constraints.NotBlank;

public class RoleUpdateDTO {
    @NotBlank(message = "New role name cannot be empty")
    private String name;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
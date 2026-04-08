package com.example.dms.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "user_")
public class User extends BaseEntity {
    @NotBlank (message = "Name cannot be empty")
    private String name;
    @NotBlank (message = "Full name cannot be empty")
    private String fullName;
    @ManyToMany
    @JoinTable(
            name = "user_role",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private List<Role> roles = new ArrayList<>();

    public User() {}

    public @NotBlank String getName() { return name; }

    public List<Role> getRoles() { return roles; }

    public @NotBlank String getFullName() { return fullName; }

    public void setName(@NotBlank String name) { this.name = name; }

    public void setRoles(List<Role> roles) { this.roles = roles; }

    public void setFullName(@NotBlank String fullName) { this.fullName = fullName; }
}

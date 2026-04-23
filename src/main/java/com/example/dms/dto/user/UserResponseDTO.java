package com.example.dms.dto.user;

import java.util.List;

public class UserResponseDTO {
    private Long id;
    private String name;
    private String fullName;
    private List<String> roles;

    public UserResponseDTO() {}

    public UserResponseDTO(Long id, String name, String fullName, List<String> roles) {
        this.id = id;
        this.name = name;
        this.fullName = fullName;
        this.roles = roles;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public List<String> getRoles() { return roles; }
    public void setRoles(List<String> roles) { this.roles = roles; }
}


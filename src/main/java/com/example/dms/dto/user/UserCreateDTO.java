package com.example.dms.dto.user;

import jakarta.validation.constraints.NotBlank;
import java.util.List;

public class UserCreateDTO {

    @NotBlank(message = "Name cannot be blank")
    private String name;

    @NotBlank(message = "Full name cannot be blank")
    private String fullName;

    private List<Long> roleIds;

    public String getName() { return name; }
    public String getFullName() { return fullName; }
    public List<Long> getRoleIds() { return roleIds; }

    public void setName(String name) { this.name = name; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setRoleIds(List<Long> roleIds) { this.roleIds = roleIds; }
}
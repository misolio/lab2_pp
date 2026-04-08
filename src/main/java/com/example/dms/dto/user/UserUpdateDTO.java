package com.example.dms.dto.user;

import java.util.List;

public class UserUpdateDTO {
    private String name;
    private String fullName;
    private List<Long> roleIds;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public List<Long> getRoleIds() { return roleIds; }
    public void setRoleIds(List<Long> roleIds) { this.roleIds = roleIds; }
}

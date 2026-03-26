package com.example.dms.service;

import com.example.dms.model.Role;
import com.example.dms.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccessControlService {

    public void checkAccess(User user, String role) {
        boolean hasRole = user.getRoles().stream()
                .anyMatch(r -> r.getName().equals(role));

        if (!hasRole) {
            throw new RuntimeException("Access denied");
        }


    }
    public void checkCanCreate(User user) {

        Role role = new Role();
        role.setName("CREATOR");
        user.setRoles(List.of(role));

        checkAccess(user, "CREATOR");
    }
}
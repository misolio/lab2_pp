package com.example.dms.service;

import com.example.dms.model.User;
import org.springframework.stereotype.Service;

@Service
public class AccessControlService {

    public void checkAccess(User user, String roleName) {
        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            throw new RuntimeException("Access denied: User has no roles");
        }

        boolean hasRole = user.getRoles().stream()
                .anyMatch(r -> r.getName().equalsIgnoreCase(roleName));

        if (!hasRole) {
            throw new RuntimeException("Access denied: Missing role " + roleName);
        }
    }

    public void checkCanCreate(User user) {
        checkAccess(user, "CREATOR");
    }

    public void checkCanUpdate(User user) {
        checkAccess(user, "EDITOR");
    }
}
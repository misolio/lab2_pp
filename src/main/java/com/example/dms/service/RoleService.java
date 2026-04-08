package com.example.dms.service;

import com.example.dms.exception.NotFoundException;
import com.example.dms.model.Role;
import com.example.dms.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public List<Role> getAll() {
        return roleRepository.findAll();
    }

    public Role getById(long id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Role not found"));
    }

    public List<Role> getByIds(List<Long> roleIds) {
        List<Role> roles = roleRepository.findAllById(roleIds);
        if (roles.size() != roleIds.size()) {
            List<Long> foundIds = roles.stream()
                    .map(Role::getId)
                    .toList();
            List<Long> missingIds = roleIds.stream()
                    .filter(id -> !foundIds.contains(id))
                    .toList();
            throw new NotFoundException("Roles not found for IDs: " + missingIds);
        }

        return roles;
    }

    public Role create(Role role) {
        return roleRepository.save(role);
    }

    public Role update (Role role) {
        return roleRepository.save(role);
    }

    public void delete(Role role) {
        roleRepository.delete(role);
    }

    public List<Role> filterRoles(List<Role> roles, String namePart) {
        if (namePart != null && !namePart.isBlank()) {
            roles = roles.stream()
                    .filter(r -> r.getName() != null && r.getName().toLowerCase().contains(namePart.toLowerCase()))
                    .toList();
        }
        return roles;
    }

    public List<Role> sortRoles(List<Role> roles, String sortBy, String order) {
        Comparator<Role> comparator;
        switch (sortBy) {
            case "name" -> comparator = Comparator.comparing(Role::getName, String.CASE_INSENSITIVE_ORDER);
            default -> comparator = Comparator.comparing(Role::getId);
        }
        if ("desc".equalsIgnoreCase(order)) comparator = comparator.reversed();
        return roles.stream().sorted(comparator).toList();
    }

    public List<Role> paginateRoles(List<Role> roles, Integer page, Integer size) {
        if (page != null && size != null) {
            int start = page * size;
            int end = Math.min(start + size, roles.size());
            if (start >= roles.size()) return List.of();
            return roles.subList(start, end);
        }
        return roles;
    }

    public List<Role> queryRoles(String namePart, String sortBy, String order, Integer page, Integer size) {
        List<Role> roles = roleRepository.findAll();
        roles = filterRoles(roles, namePart);
        roles = sortRoles(roles, sortBy, order);
        roles = paginateRoles(roles, page, size);
        return roles;
    }
}
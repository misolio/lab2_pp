package com.example.dms.service;

import com.example.dms.dto.role.RoleCreateDTO;
import com.example.dms.dto.role.RoleResponseDTO;
import com.example.dms.dto.role.RoleUpdateDTO;
import com.example.dms.model.Role;
import com.example.dms.repository.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Comparator;
import java.util.List;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    private RoleResponseDTO mapToResponse(Role role) {
        return new RoleResponseDTO(role.getId(), role.getName());
    }

    public List<RoleResponseDTO> getAll() {
        return roleRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    public RoleResponseDTO getById(long id) {
        return roleRepository.findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new RuntimeException("Role not found"));
    }

    public List<Role> getByIds(List<Long> roleIds) {
        List<Role> roles = roleRepository.findAllById(roleIds);
        if (roles.size() != roleIds.size()) {
            List<Long> foundIds = roles.stream().map(Role::getId).toList();
            List<Long> missingIds = roleIds.stream()
                    .filter(id -> !foundIds.contains(id))
                    .toList();
            throw new RuntimeException("Roles not found for IDs: " + missingIds);
        }
        return roles;
    }

    @Transactional
    public RoleResponseDTO create(RoleCreateDTO dto) {
        Role role = new Role();
        role.setName(dto.getName());
        return mapToResponse(roleRepository.save(role));
    }

    @Transactional
    public RoleResponseDTO update(long id, RoleUpdateDTO dto) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        role.setName(dto.getName());
        return mapToResponse(roleRepository.save(role));
    }

    @Transactional
    public void delete(long id) {
        if (!roleRepository.existsById(id)) {
            throw new RuntimeException("Role not found");
        }
        roleRepository.deleteById(id);
    }

    public List<RoleResponseDTO> queryRoles(String namePart, String sortBy, String order, Integer page, Integer size) {
        List<Role> roles = roleRepository.findAll();

        if (namePart != null && !namePart.isBlank()) {
            roles = roles.stream()
                    .filter(r -> r.getName() != null && r.getName().toLowerCase().contains(namePart.toLowerCase()))
                    .toList();
        }

        Comparator<Role> comparator = switch (sortBy != null ? sortBy : "id") {
            case "name" -> Comparator.comparing(Role::getName, String.CASE_INSENSITIVE_ORDER);
            default -> Comparator.comparing(Role::getId);
        };
        if ("desc".equalsIgnoreCase(order)) comparator = comparator.reversed();

        roles = roles.stream().sorted(comparator).toList();

        if (page != null && size != null) {
            int start = page * size;
            int end = Math.min(start + size, roles.size());
            if (start >= roles.size()) roles = List.of();
            else roles = roles.subList(start, end);
        }
        return roles.stream().map(this::mapToResponse).toList();
    }
}
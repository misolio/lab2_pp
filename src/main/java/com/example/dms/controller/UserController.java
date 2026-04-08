package com.example.dms.controller;

import com.example.dms.dto.user.UserUpdateDTO;
import com.example.dms.model.User;
import com.example.dms.service.RoleService;
import com.example.dms.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;
    private final RoleService roleService;

    public UserController(UserService service, RoleService roleService) {
        this.service = service;
        this.roleService = roleService;
    }

    @GetMapping
    public List<User> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<User> create(@Valid @RequestBody User user) {
        return ResponseEntity.status(201).body(service.create(user));
    }

    @PutMapping("/{id}")
    public User update(@PathVariable long id, @RequestBody UserUpdateDTO dto) {
        User user = service.getById(id);

        if (dto.getName() != null && !dto.getName().isBlank()) {
            user.setName(dto.getName());
        }

        if (dto.getFullName() != null && !dto.getFullName().isBlank()) {
            user.setFullName(dto.getFullName());
        }

        if (dto.getRoleIds() != null && !dto.getRoleIds().isEmpty()) {
            user.setRoles(roleService.getByIds(dto.getRoleIds()));
        }

        return service.update(user);
    }

    @DeleteMapping ("/{id}")
    public void delete(@PathVariable long id) {
        User user = service.getById(id);
        service.delete(user);
    }

    @GetMapping("/query")
    public List<User> queryUsers(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String fullName,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String order,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size
    ) {
        return service.queryUsers(name, fullName, sortBy, order, page, size);
    }
}
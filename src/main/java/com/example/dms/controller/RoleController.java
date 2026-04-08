package com.example.dms.controller;

import com.example.dms.model.Role;
import com.example.dms.service.RoleService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles")
public class RoleController {

    private final RoleService service;

    public RoleController(RoleService service) {
        this.service = service;
    }

    @GetMapping
    public List<Role> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Role getById(@PathVariable long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<Role> create(@Valid @RequestBody Role role) {
        return ResponseEntity.status(201).body(service.create(role));
    }

    @PutMapping ("/{id}")
    public Role update(@PathVariable long id, @RequestBody Role updateRole) {
        Role role = service.getById(id);
        if (updateRole.getName() != null) {
            role.setName(updateRole.getName());
        }
        return service.update(role);
    }

    @DeleteMapping ("/{id}")
    public void delete(@PathVariable long id){
        Role role = service.getById(id);
        service.delete(role);
    }

    @GetMapping("/query")
    public List<Role> queryRoles(
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String order,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size
    ) {
        return service.queryRoles(name, sortBy, order, page, size);
    }
}
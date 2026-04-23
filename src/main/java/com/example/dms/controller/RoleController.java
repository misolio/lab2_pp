package com.example.dms.controller;

import com.example.dms.dto.role.RoleCreateDTO;
import com.example.dms.dto.role.RoleResponseDTO;
import com.example.dms.dto.role.RoleUpdateDTO;
import com.example.dms.service.RoleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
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
    public List<RoleResponseDTO> getAll(
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String order,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size
    ) {
        return service.queryRoles(name, sortBy, order, page, size);
    }

    @GetMapping("/{id}")
    public RoleResponseDTO getById(@PathVariable long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RoleResponseDTO create(@Valid @RequestBody RoleCreateDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public RoleResponseDTO update(@PathVariable long id, @Valid @RequestBody RoleUpdateDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        service.delete(id);
    }
}
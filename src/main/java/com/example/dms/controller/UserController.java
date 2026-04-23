package com.example.dms.controller;

import com.example.dms.dto.user.UserCreateDTO;
import com.example.dms.dto.user.UserUpdateDTO;
import com.example.dms.dto.user.UserResponseDTO;
import com.example.dms.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<UserResponseDTO> getAll(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String fullName,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String order,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size
    ) {
        return service.queryUsers(name, fullName, sortBy, order, page, size);
    }

    @GetMapping("/{id}")
    public UserResponseDTO getById(@PathVariable long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDTO create(@Valid @RequestBody UserCreateDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public UserResponseDTO update(@PathVariable long id, @Valid @RequestBody UserUpdateDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
        service.delete(id);
    }
}
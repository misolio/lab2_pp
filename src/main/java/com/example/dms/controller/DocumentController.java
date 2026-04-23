package com.example.dms.controller;

import com.example.dms.dto.document.DocumentCreateDTO;
import com.example.dms.dto.document.DocumentResponseDTO;
import com.example.dms.dto.document.DocumentUpdateDTO;
import com.example.dms.service.DocumentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    private final DocumentService service;

    public DocumentController(DocumentService service) {
        this.service = service;
    }
    @GetMapping
    public List<DocumentResponseDTO> getAll(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String title,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String order,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size
    ) {
        return service.queryDocuments(status, title, sortBy, order, page, size);
    }

    @GetMapping("/{id}")
    public DocumentResponseDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DocumentResponseDTO create(@Valid @RequestBody DocumentCreateDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public DocumentResponseDTO update(@PathVariable Long id, @RequestBody DocumentUpdateDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
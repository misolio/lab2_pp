package com.example.dms.controller;

import com.example.dms.model.Document;
import com.example.dms.model.Status;
import com.example.dms.service.DocumentService;
import com.example.dms.service.StatusService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.dms.dto.document.DocumentUpdateDTO;

import java.util.List;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    private final DocumentService service;
    private final StatusService statusService;

    public DocumentController(DocumentService service, StatusService statusService) {
        this.service = service;
        this.statusService = statusService;
    }

    @GetMapping
    public List<Document> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Document getById(@PathVariable long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<Document> create(@Valid @RequestBody Document document ) {
        return ResponseEntity.status(201).body(service.create(document));
    }

}

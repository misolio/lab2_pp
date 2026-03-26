package com.example.dms.controller;

import com.example.dms.model.Document;
import com.example.dms.model.User;
import com.example.dms.service.DocumentService;
import org.springframework.http.ResponseEntity;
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
    public List<Document> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Document getById(@PathVariable long id) {
        return service.getById(id);
    }

    @PostMapping
    public ResponseEntity<Document> create(@RequestBody Document document ) {
        return ResponseEntity.status(201).body(service.create(document));
    }
}

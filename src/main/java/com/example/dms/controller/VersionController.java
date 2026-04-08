package com.example.dms.controller;

import com.example.dms.model.Document;
import com.example.dms.model.User;
import com.example.dms.model.Version;
import com.example.dms.service.VersionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/versions")
public class VersionController {

    private final VersionService service;

    public VersionController(VersionService versionService) {
        this.service = versionService;
    }

    @GetMapping
    public List<Version> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Version getById(@PathVariable long id) {
        return service.getById(id);
    }

    @PostMapping
    public Version create(@Valid @RequestBody VersionRequest request) {
        return service.createVersion(request.getDocument(), request.getContent(), request.getUser());
    }

    public static class VersionRequest {
        private Document document;
        private String content;
        private User user;

        public Document getDocument() { return document; }
        public void setDocument(Document document) { this.document = document; }

        public String getContent() { return content; }
        public void setContent(String content) { this.content = content; }

        public User getUser() { return user; }
        public void setUser(User user) { this.user = user; }
    }

    @DeleteMapping ("/{id}")
    public void delete(@PathVariable long id) {
        Version version = service.getById(id);
        service.delete(version);
    }
}
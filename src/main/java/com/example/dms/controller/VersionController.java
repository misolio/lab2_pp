package com.example.dms.controller;

import com.example.dms.model.Document;
import com.example.dms.model.User;
import com.example.dms.model.Version;
import com.example.dms.service.VersionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/versions")
public class VersionController {

    private final VersionService versionService;

    public VersionController(VersionService versionService) {
        this.versionService = versionService;
    }

    @GetMapping
    public List<Version> getAll() {
        return versionService.getAll();
    }

    @GetMapping("/{id}")
    public Version getById(@PathVariable long id) {
        return versionService.getById(id);
    }

    @PostMapping
    public Version create(@RequestBody VersionRequest request) {
        return versionService.createVersion(request.getDocument(), request.getContent(), request.getUser());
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
}
package com.example.dms.service;

import com.example.dms.model.*;
import com.example.dms.repository.DocumentRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
@Service
public class DocumentService {

    private final DocumentRepository documentRepository;

    public DocumentService(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    public List<Document> getAll() {
        return documentRepository.findAll();
    }

    public Document getById(Long id) {
        return documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));
    }

    public Document create(Document document) {
        return documentRepository.save(document);
    }

    public Document update(Document document) {
        return documentRepository.save(document);
    }

}
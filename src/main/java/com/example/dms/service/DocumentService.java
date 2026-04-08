package com.example.dms.service;

import com.example.dms.exception.NotFoundException;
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
                .orElseThrow(() -> new NotFoundException("Document not found"));
    }

    public Document create(Document document) {
        return documentRepository.save(document);
    }

    public Document update(Document document) {
        return documentRepository.save(document);
    }

    public void delete(Document document) {
        documentRepository.delete(document);
    }

    public List<Document> filterDocuments(List<Document> docs, String statusName, String titlePart) {
        if (statusName != null && !statusName.isBlank()) {
            docs = docs.stream()
                    .filter(d -> d.getStatus() != null && d.getStatus().getName().equalsIgnoreCase(statusName))
                    .toList();
        }
        if (titlePart != null && !titlePart.isBlank()) {
            docs = docs.stream()
                    .filter(d -> d.getTitle() != null && d.getTitle().toLowerCase().contains(titlePart.toLowerCase()))
                    .toList();
        }
        return docs;
    }

    public List<Document> sortDocuments(List<Document> docs, String sortBy, String order) {
        Comparator<Document> comparator;
        switch (sortBy) {
            case "title" -> comparator = Comparator.comparing(Document::getTitle, String.CASE_INSENSITIVE_ORDER);
            case "createdAt" -> comparator = Comparator.comparing(Document::getCreatedAt);
            default -> comparator = Comparator.comparing(Document::getId);
        }
        if ("desc".equalsIgnoreCase(order)) comparator = comparator.reversed();
        return docs.stream().sorted(comparator).toList();
    }

    public List<Document> paginateDocuments(List<Document> docs, Integer page, Integer size) {
        if (page != null && size != null) {
            int start = page * size;
            int end = Math.min(start + size, docs.size());
            if (start >= docs.size()) return List.of();
            return docs.subList(start, end);
        }
        return docs;
    }

    public List<Document> queryDocuments(String statusName, String titlePart, String sortBy, String order, Integer page, Integer size) {
        List<Document> docs = documentRepository.findAll();
        docs = filterDocuments(docs, statusName, titlePart);
        docs = sortDocuments(docs, sortBy, order);
        docs = paginateDocuments(docs, page, size);
        return docs;
    }
}
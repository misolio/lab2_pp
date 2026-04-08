package com.example.dms.repository;

import com.example.dms.model.Document;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class DocumentRepository {

    private final Map<Long, Document> storage = new HashMap<>();
    private Long currentId = 1L;

    public Document save(Document document) {
        if (document.getId() == null) {
            document = new Document(
                    document.getTitle(),
                    document.getContent()
            );
        }
        storage.put(document.getId(), document);
        return document;
    }

    public List<Document> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<Document> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

}
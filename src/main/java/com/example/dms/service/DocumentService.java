package com.example.dms.service;

import com.example.dms.dto.document.DocumentCreateDTO;
import com.example.dms.dto.document.DocumentResponseDTO;
import com.example.dms.dto.document.DocumentUpdateDTO;
import com.example.dms.model.Document;
import com.example.dms.model.Status;
import com.example.dms.repository.DocumentRepository;
import com.example.dms.repository.StatusRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final StatusRepository statusRepository;

    public DocumentService(DocumentRepository documentRepository, StatusRepository statusRepository) {
        this.documentRepository = documentRepository;
        this.statusRepository = statusRepository;
    }

    private DocumentResponseDTO mapToResponse(Document doc) {
        String name = (doc.getStatus() != null) ? doc.getStatus().getName() : "No Status";
        return new DocumentResponseDTO(
                doc.getId(),
                doc.getTitle(),
                doc.getContent(),
                name,
                doc.getCreatedAt()
        );
    }

    public List<DocumentResponseDTO> getAll() {
        return documentRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    public DocumentResponseDTO getById(Long id) {
        Document doc = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));
        return mapToResponse(doc);
    }

    public DocumentResponseDTO create(DocumentCreateDTO dto) {
        Document doc = new Document();
        doc.setTitle(dto.getTitle());
        doc.setContent(dto.getContent());

        if (dto.getStatusId() != null) {
            Status status = statusRepository.findById(dto.getStatusId())
                    .orElseThrow(() -> new RuntimeException("Status not found"));
            doc.setStatus(status);
        }

        return mapToResponse(documentRepository.save(doc));
    }

    public DocumentResponseDTO update(Long id, DocumentUpdateDTO dto) {
        Document doc = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        if (dto.getTitle() != null) doc.setTitle(dto.getTitle());
        if (dto.getContent() != null) doc.setContent(dto.getContent());

        if (dto.getStatusId() != null) {
            Status status = statusRepository.findById(dto.getStatusId())
                    .orElseThrow(() -> new RuntimeException("Status not found"));
            doc.setStatus(status);
        }

        return mapToResponse(documentRepository.save(doc));
    }

    public void delete(Long id) {
        if (!documentRepository.existsById(id)) {
            throw new RuntimeException("Document not found");
        }
        documentRepository.deleteById(id);
    }


    public List<DocumentResponseDTO> queryDocuments(String statusName, String titlePart, String sortBy, String order, Integer page, Integer size) {
        List<Document> docs = documentRepository.findAll();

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

        Comparator<Document> comparator = switch (sortBy) {
            case "title" -> Comparator.comparing(Document::getTitle, String.CASE_INSENSITIVE_ORDER);
            default -> Comparator.comparing(Document::getId);
        };
        if ("desc".equalsIgnoreCase(order)) comparator = comparator.reversed();
        docs = docs.stream().sorted(comparator).toList();

        if (page != null && size != null) {
            int start = Math.min(page * size, docs.size());
            int end = Math.min(start + size, docs.size());
            docs = docs.subList(start, end);
        }

        return docs.stream().map(this::mapToResponse).toList();
    }
    public Document getByIdEntity(Long id) {
        return documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));
    }
}
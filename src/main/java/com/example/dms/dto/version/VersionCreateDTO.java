package com.example.dms.dto.version;

import jakarta.validation.constraints.NotBlank;

public class VersionCreateDTO {
    @NotBlank
    private String content;
    private Long documentId;

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Long getDocumentId() { return documentId; }
    public void setDocumentId(Long documentId) { this.documentId = documentId;}
}
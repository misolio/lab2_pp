package com.example.dms.dto.document;

import java.time.LocalDateTime;

public class DocumentResponseDTO {
    private Long id;
    private String title;
    private String content;
    private String statusName;
    private LocalDateTime createdAt;
    public DocumentResponseDTO() {}

    public DocumentResponseDTO(Long id, String title, String content, String statusName, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.statusName = statusName;
        this.createdAt = createdAt;
    }

    // Гетери та сетери
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getStatusName() { return statusName; }
    public void setStatusName(String statusName) { this.statusName = statusName; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}

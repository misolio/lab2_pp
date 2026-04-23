package com.example.dms.dto.document;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DocumentCreateDTO {

    @NotBlank(message = "Title is mandatory")
    @Size(min = 2, max = 100, message = "Title must be between 2 and 100 characters")
    private String title;

    @NotBlank(message = "Content cannot be empty")
    private String content;

    @NotNull(message = "Status ID is required")
    private Long statusId;

    // Конструктори
    public DocumentCreateDTO() {}

    public DocumentCreateDTO(String title, String content, Long statusId) {
        this.title = title;
        this.content = content;
        this.statusId = statusId;
    }

    // Гетери та сетери
    public String getTitle() { return title; }

    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }

    public void setContent(String content) { this.content = content; }

    public Long getStatusId() { return statusId; }

    public void setStatusId(Long statusId) { this.statusId = statusId; }
}
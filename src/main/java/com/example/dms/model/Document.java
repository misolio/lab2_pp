package com.example.dms.model;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
public class Document extends BaseEntity{
    @ManyToOne
    private Status status;
    @NotBlank (message = "Title cannot be empty")
    private String title;
    @NotBlank (message = "Content cannot be empty")
    @Column(length = 10000)
    private String content;
    @OneToOne(mappedBy = "document", cascade = CascadeType.ALL)
    @JsonManagedReference
    private AuditLog auditLog;
    private LocalDateTime createdAt;

    public Document() {
        this.createdAt = LocalDateTime.now();
    }

    public Document(@NotBlank String title, @NotBlank String content, User author) {
        this.title = title;
        this.content = content;
        this.createdAt = LocalDateTime.now();
    }

    public Status getStatus() { return status; }

    public @NotBlank String getTitle() { return title; }

    public String getContent (){ return content; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setContent(@NotBlank String content) { this.content = content; }

    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public void setStatus(Status status) { this.status = status; }

    public void setTitle(@NotBlank String title) { this.title = title; }

    public AuditLog getAuditLog() { return auditLog; }

    public void setAuditLog(AuditLog auditLog) { this.auditLog = auditLog; }

}

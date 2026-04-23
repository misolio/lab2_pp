package com.example.dms.controller;

import com.example.dms.dto.document.DocumentCreateDTO;
import com.example.dms.dto.document.DocumentResponseDTO;
import com.example.dms.dto.document.DocumentUpdateDTO; // Не забудь створити це DTO
import com.example.dms.model.Document;
import com.example.dms.model.User;
import com.example.dms.service.WorkflowService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/workflow")
public class WorkflowController {

    private final WorkflowService workflowService;

    public WorkflowController(WorkflowService workflowService) {
        this.workflowService = workflowService;
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public DocumentResponseDTO createDocument(@Valid @RequestBody DocumentCreateDTO dto) {
        User user = new User();
        user.setId(1L); // Заглушка

        Document document = new Document();
        document.setTitle(dto.getTitle());
        document.setContent(dto.getContent());

        return workflowService.createDocument(document, user);
    }

    @PutMapping("/{id}/update")
    public DocumentResponseDTO updateDocument(
            @PathVariable Long id,
            @Valid @RequestBody DocumentUpdateDTO dto) {

        User user = new User();
        user.setId(1L); // Заглушка

        return workflowService.updateDocument(id, dto.getContent(), user);
    }

    @PostMapping("/{id}/approve")
    public DocumentResponseDTO approve(@PathVariable Long id) {
        User user = new User();
        user.setId(1L);

        return workflowService.approveDocument(id, user);
    }
}
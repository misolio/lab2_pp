package com.example.dms.controller;

import com.example.dms.model.Document;
import com.example.dms.model.User;
import com.example.dms.service.WorkflowService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/workflow")
public class WorkflowController {

    private final WorkflowService workflowService;

    public WorkflowController(WorkflowService workflowService) {
        this.workflowService = workflowService;
    }

    @PostMapping("/create")
    public Document createDocument(@Valid @RequestBody Document document) {
        User user = new User();
        user.setId(1L);

        return workflowService.createDocument(document, user);
    }

    @PostMapping ("/{id}/approve")
    public Document approve(@PathVariable Long id) {

        User user = new User();
        user.setId(1L);

        return workflowService.approveDocument(id, user);
    }
}
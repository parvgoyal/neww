package com.example.workflow.controller;

import com.example.workflow.entity.WorkflowStepApproverTemplate;
import com.example.workflow.service.WorkflowStepApproverTemplateService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/workflow/approver-templates")
public class WorkflowStepApproverTemplateController {

    private final WorkflowStepApproverTemplateService service;

    public WorkflowStepApproverTemplateController(WorkflowStepApproverTemplateService service) {
        this.service = service;
    }

    @GetMapping
    public List<WorkflowStepApproverTemplate> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public WorkflowStepApproverTemplate getOne(@PathVariable UUID id) {
        return service.findById(id);
    }

    @PostMapping
    public WorkflowStepApproverTemplate create(@RequestBody WorkflowStepApproverTemplate approverTemplate) {
        return service.save(approverTemplate);
    }

    @PutMapping("/{id}")
    public WorkflowStepApproverTemplate update(@PathVariable UUID id, @RequestBody WorkflowStepApproverTemplate approverTemplate) {
        approverTemplate.setId(id);
        return service.save(approverTemplate);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}

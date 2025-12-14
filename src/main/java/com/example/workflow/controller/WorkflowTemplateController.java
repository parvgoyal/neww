package com.example.workflow.controller;

import com.example.workflow.entity.WorkflowTemplate;
import com.example.workflow.service.WorkflowTemplateService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/workflow/templates")
public class WorkflowTemplateController {

    private final WorkflowTemplateService service;

    public WorkflowTemplateController(WorkflowTemplateService service) {
        this.service = service;
    }

    @GetMapping
    public List<WorkflowTemplate> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public WorkflowTemplate getOne(@PathVariable UUID id) {
        return service.findById(id);
    }

    @PostMapping
    public WorkflowTemplate create(@RequestBody WorkflowTemplate template) {
        return service.save(template);
    }

    @PutMapping("/{id}")
    public WorkflowTemplate update(@PathVariable UUID id, @RequestBody WorkflowTemplate template) {
        template.setId(id);
        return service.save(template);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}

package com.example.workflow.controller;

import com.example.workflow.entity.WorkflowStepTemplate;
import com.example.workflow.service.WorkflowStepTemplateService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/workflow/step-templates")
public class WorkflowStepTemplateController {

    private final WorkflowStepTemplateService service;

    public WorkflowStepTemplateController(WorkflowStepTemplateService service) {
        this.service = service;
    }

    @GetMapping
    public List<WorkflowStepTemplate> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public WorkflowStepTemplate getOne(@PathVariable UUID id) {
        return service.findById(id);
    }

    @PostMapping
    public WorkflowStepTemplate create(@RequestBody WorkflowStepTemplate stepTemplate) {
        return service.save(stepTemplate);
    }

    @PutMapping("/{id}")
    public WorkflowStepTemplate update(@PathVariable UUID id, @RequestBody WorkflowStepTemplate stepTemplate) {
        stepTemplate.setId(id);
        return service.save(stepTemplate);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}

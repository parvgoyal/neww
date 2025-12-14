package com.example.workflow.controller;

import com.example.workflow.entity.WorkflowStepInstance;
import com.example.workflow.service.WorkflowStepInstanceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/workflow/step-instances")
public class WorkflowStepInstanceController {

    private final WorkflowStepInstanceService service;

    public WorkflowStepInstanceController(WorkflowStepInstanceService service) {
        this.service = service;
    }

    @GetMapping
    public List<WorkflowStepInstance> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public WorkflowStepInstance getOne(@PathVariable UUID id) {
        return service.findById(id);
    }

    @PostMapping
    public WorkflowStepInstance create(@RequestBody WorkflowStepInstance instance) {
        return service.save(instance);
    }

    @PutMapping("/{id}")
    public WorkflowStepInstance update(@PathVariable UUID id, @RequestBody WorkflowStepInstance instance) {
        instance.setId(id);
        return service.save(instance);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}

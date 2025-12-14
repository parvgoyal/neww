package com.example.workflow.controller;

import com.example.workflow.entity.WorkflowInstance;
import com.example.workflow.service.WorkflowInstanceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/workflow/instances")
public class WorkflowInstanceController {

    private final WorkflowInstanceService service;

    public WorkflowInstanceController(WorkflowInstanceService service) {
        this.service = service;
    }

    @GetMapping
    public List<WorkflowInstance> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public WorkflowInstance getOne(@PathVariable UUID id) {
        return service.findById(id);
    }

    @PostMapping
    public WorkflowInstance create(@RequestBody WorkflowInstance instance) {
        return service.save(instance);
    }

    @PutMapping("/{id}")
    public WorkflowInstance update(@PathVariable UUID id, @RequestBody WorkflowInstance instance) {
        instance.setId(id);
        return service.save(instance);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}

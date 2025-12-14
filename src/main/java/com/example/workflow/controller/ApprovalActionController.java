package com.example.workflow.controller;

import com.example.workflow.entity.ApprovalAction;
import com.example.workflow.service.ApprovalActionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/workflow/actions")
public class ApprovalActionController {

    private final ApprovalActionService service;

    public ApprovalActionController(ApprovalActionService service) {
        this.service = service;
    }

    @GetMapping
    public List<ApprovalAction> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ApprovalAction getOne(@PathVariable UUID id) {
        return service.findById(id);
    }

    @PostMapping
    public ApprovalAction create(@RequestBody ApprovalAction action) {
        return service.save(action);
    }

    @PutMapping("/{id}")
    public ApprovalAction update(@PathVariable UUID id, @RequestBody ApprovalAction action) {
        action.setId(id);
        return service.save(action);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }
}

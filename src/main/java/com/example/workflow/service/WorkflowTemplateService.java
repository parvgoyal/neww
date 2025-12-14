package com.example.workflow.service;

import com.example.workflow.entity.WorkflowTemplate;
import com.example.workflow.repository.WorkflowTemplateRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class WorkflowTemplateService {

    private final WorkflowTemplateRepository repo;

    public WorkflowTemplateService(WorkflowTemplateRepository repo) {
        this.repo = repo;
    }

    public List<WorkflowTemplate> findAll() {
        return repo.findAll();
    }

    public WorkflowTemplate findById(UUID id) {
        return repo.findById(id).orElse(null);
    }

    public WorkflowTemplate save(WorkflowTemplate template) {
        return repo.save(template);
    }

    public void delete(UUID id) {
        repo.deleteById(id);
    }
}

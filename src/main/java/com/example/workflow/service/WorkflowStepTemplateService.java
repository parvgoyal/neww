package com.example.workflow.service;

import com.example.workflow.entity.WorkflowStepTemplate;
import com.example.workflow.repository.WorkflowStepTemplateRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class WorkflowStepTemplateService {

    private final WorkflowStepTemplateRepository repo;

    public WorkflowStepTemplateService(WorkflowStepTemplateRepository repo) {
        this.repo = repo;
    }

    public List<WorkflowStepTemplate> findAll() {
        return repo.findAll();
    }

    public WorkflowStepTemplate findById(UUID id) {
        return repo.findById(id).orElse(null);
    }

    public WorkflowStepTemplate save(WorkflowStepTemplate stepTemplate) {
        return repo.save(stepTemplate);
    }

    public void delete(UUID id) {
        repo.deleteById(id);
    }
}

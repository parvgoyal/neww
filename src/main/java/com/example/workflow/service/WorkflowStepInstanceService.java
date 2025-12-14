package com.example.workflow.service;

import com.example.workflow.entity.WorkflowStepInstance;
import com.example.workflow.repository.WorkflowStepInstanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class WorkflowStepInstanceService {

    private final WorkflowStepInstanceRepository repo;

    public WorkflowStepInstanceService(WorkflowStepInstanceRepository repo) {
        this.repo = repo;
    }

    public List<WorkflowStepInstance> findAll() {
        return repo.findAll();
    }

    public WorkflowStepInstance findById(UUID id) {
        return repo.findById(id).orElse(null);
    }

    public WorkflowStepInstance save(WorkflowStepInstance stepInstance) {
        return repo.save(stepInstance);
    }

    public void delete(UUID id) {
        repo.deleteById(id);
    }
}

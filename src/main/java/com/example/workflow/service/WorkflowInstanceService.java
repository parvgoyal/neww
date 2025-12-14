package com.example.workflow.service;

import com.example.workflow.entity.WorkflowInstance;
import com.example.workflow.repository.WorkflowInstanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class WorkflowInstanceService {

    private final WorkflowInstanceRepository repo;

    public WorkflowInstanceService(WorkflowInstanceRepository repo) {
        this.repo = repo;
    }

    public List<WorkflowInstance> findAll() {
        return repo.findAll();
    }

    public WorkflowInstance findById(UUID id) {
        return repo.findById(id).orElse(null);
    }

    public WorkflowInstance save(WorkflowInstance instance) {
        return repo.save(instance);
    }

    public void delete(UUID id) {
        repo.deleteById(id);
    }
}

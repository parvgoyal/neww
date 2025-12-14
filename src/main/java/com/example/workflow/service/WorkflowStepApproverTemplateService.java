package com.example.workflow.service;

import com.example.workflow.entity.WorkflowStepApproverTemplate;
import com.example.workflow.repository.WorkflowStepApproverTemplateRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class WorkflowStepApproverTemplateService {

    private final WorkflowStepApproverTemplateRepository repo;

    public WorkflowStepApproverTemplateService(WorkflowStepApproverTemplateRepository repo) {
        this.repo = repo;
    }

    public List<WorkflowStepApproverTemplate> findAll() {
        return repo.findAll();
    }

    public WorkflowStepApproverTemplate findById(UUID id) {
        return repo.findById(id).orElse(null);
    }

    public WorkflowStepApproverTemplate save(WorkflowStepApproverTemplate approver) {
        return repo.save(approver);
    }

    public void delete(UUID id) {
        repo.deleteById(id);
    }
}

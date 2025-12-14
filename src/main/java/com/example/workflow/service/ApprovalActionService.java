package com.example.workflow.service;

import com.example.workflow.entity.ApprovalAction;
import com.example.workflow.repository.ApprovalActionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ApprovalActionService {

    private final ApprovalActionRepository repo;

    public ApprovalActionService(ApprovalActionRepository repo) {
        this.repo = repo;
    }

    public List<ApprovalAction> findAll() {
        return repo.findAll();
    }

    public ApprovalAction findById(UUID id) {
        return repo.findById(id).orElse(null);
    }

    public ApprovalAction save(ApprovalAction action) {
        return repo.save(action);
    }

    public void delete(UUID id) {
        repo.deleteById(id);
    }
}

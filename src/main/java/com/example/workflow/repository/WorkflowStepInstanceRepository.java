package com.example.workflow.repository;

import com.example.workflow.entity.WorkflowStepInstance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface WorkflowStepInstanceRepository extends JpaRepository<WorkflowStepInstance, UUID> {
}

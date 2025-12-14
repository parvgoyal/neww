package com.example.workflow.repository;

import com.example.workflow.entity.WorkflowInstance;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface WorkflowInstanceRepository extends JpaRepository<WorkflowInstance, UUID> {
}

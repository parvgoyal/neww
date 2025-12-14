package com.example.workflow.repository;

import com.example.workflow.entity.ApprovalAction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface ApprovalActionRepository extends JpaRepository<ApprovalAction, UUID> {
}

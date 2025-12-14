package com.example.workflow.entity;

import jakarta.persistence.*;
import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "approval_action")
public class ApprovalAction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private UUID workflowStepInstanceId;

    @Column(nullable = false)
    private UUID approverUserId;

    @Column(nullable = false)
    private String action;

    @Column(columnDefinition = "TEXT")
    private String comment;

    @Column(nullable = false)
    private Date actedAt = new Date();

    public ApprovalAction() {}

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getWorkflowStepInstanceId() { return workflowStepInstanceId; }
    public void setWorkflowStepInstanceId(UUID workflowStepInstanceId) { this.workflowStepInstanceId = workflowStepInstanceId; }

    public UUID getApproverUserId() { return approverUserId; }
    public void setApproverUserId(UUID approverUserId) { this.approverUserId = approverUserId; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public Date getActedAt() { return actedAt; }
    public void setActedAt(Date actedAt) { this.actedAt = actedAt; }
}

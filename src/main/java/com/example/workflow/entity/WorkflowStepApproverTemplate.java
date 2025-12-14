package com.example.workflow.entity;

import jakarta.persistence.*;
import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "workflow_step_approver_template")
public class WorkflowStepApproverTemplate {



    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "step_template_id", nullable = false)
    private UUID stepTemplateId;

    @Column(name = "approver_type", length = 20, nullable = false)
    private String approverType;  // USER | ROLE | DEPARTMENT | DYNAMIC

    @Column(name = "approver_ref_id")
    private UUID approverRefId;

    @Column(name = "dynamic_key", length = 100)
    private String dynamicKey;

    @Column(name = "is_mandatory", nullable = false)
    private Boolean isMandatory = true;

    @Column(name = "created_at", nullable = false)
    private Date createdAt;

    public WorkflowStepApproverTemplate() {
        this.createdAt = new Date();
    }

    // getters and setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getStepTemplateId() { return stepTemplateId; }
    public void setStepTemplateId(UUID stepTemplateId) { this.stepTemplateId = stepTemplateId; }

    public String getApproverType() { return approverType; }
    public void setApproverType(String approverType) { this.approverType = approverType; }

    public UUID getApproverRefId() { return approverRefId; }
    public void setApproverRefId(UUID approverRefId) { this.approverRefId = approverRefId; }

    public String getDynamicKey() { return dynamicKey; }
    public void setDynamicKey(String dynamicKey) { this.dynamicKey = dynamicKey; }

    public Boolean getIsMandatory() { return isMandatory; }
    public void setIsMandatory(Boolean isMandatory) { this.isMandatory = isMandatory; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
}

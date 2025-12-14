package com.example.workflow.entity;

import jakarta.persistence.*;
import java.util.Date;
import java.util.UUID;

@Entity
@Table(
        name = "workflow_step_template",
        uniqueConstraints = {
                @UniqueConstraint(name = "uq_step_order", columnNames = {"workflow_template_id", "step_order"})
        }
)
public class WorkflowStepTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "workflow_template_id", nullable = false)
    private UUID workflowTemplateId;

    @Column(name = "step_order", nullable = false)
    private Integer stepOrder;

    @Column(name = "name", length = 200, nullable = false)
    private String name;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "approval_rule", length = 20, nullable = false)
    private String approvalRule;  // ANY | ALL | N_OF_M

    @Column(name = "required_count")
    private Integer requiredCount;

    @Column(name = "sla_hours")
    private Integer slaHours;

    @Column(name = "is_optional", nullable = false)
    private Boolean isOptional = false;

    @Column(name = "created_at", nullable = false)
    private Date createdAt;

    @Column(name = "updated_at", nullable = false)
    private Date updatedAt;

    public WorkflowStepTemplate() {
        Date now = new Date();
        this.createdAt = now;
        this.updatedAt = now;
    }

    // getters and setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public UUID getWorkflowTemplateId() { return workflowTemplateId; }
    public void setWorkflowTemplateId(UUID workflowTemplateId) { this.workflowTemplateId = workflowTemplateId; }

    public Integer getStepOrder() { return stepOrder; }
    public void setStepOrder(Integer stepOrder) { this.stepOrder = stepOrder; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getApprovalRule() { return approvalRule; }
    public void setApprovalRule(String approvalRule) { this.approvalRule = approvalRule; }

    public Integer getRequiredCount() { return requiredCount; }
    public void setRequiredCount(Integer requiredCount) { this.requiredCount = requiredCount; }

    public Integer getSlaHours() { return slaHours; }
    public void setSlaHours(Integer slaHours) { this.slaHours = slaHours; }

    public Boolean getIsOptional() { return isOptional; }
    public void setIsOptional(Boolean isOptional) { this.isOptional = isOptional; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    public Date getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Date updatedAt) { this.updatedAt = updatedAt; }
}

package com.example.workflow.dto;

import java.util.List;
import java.util.UUID;

public class FullWorkflowTemplateRequest {
    public String name;
    public String description;
    public UUID departmentId;
    public String moduleKey;
    public String approvalMode; // STEP_BY_STEP | ALL_AT_ONCE
    public Boolean isDefault;
    public Boolean isActive;
    public Integer version;
    public UUID createdBy;
    public List<StepDto> steps;

    public static class StepDto {
        public Integer stepOrder;
        public String name;
        public String description;
        public String approvalRule; // ANY | ALL | N_OF_M
        public Integer requiredCount; // used when N_OF_M
        public Integer slaHours;
        public Boolean isOptional;
        public List<ApproverDto> approvers;
    }

    public static class ApproverDto {
        public String approverType; // USER | ROLE | DEPARTMENT | DYNAMIC
        public UUID approverRefId;
        public String dynamicKey;
        public Boolean isMandatory;
    }
}

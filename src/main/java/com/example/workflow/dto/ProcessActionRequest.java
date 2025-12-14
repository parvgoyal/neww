package com.example.workflow.dto;

import java.util.UUID;

public class ProcessActionRequest {
    public UUID workflowStepInstanceId;
    public UUID approverUserId;
    public String action; // APPROVED | REJECTED | REASSIGNED
    public String comment;
}

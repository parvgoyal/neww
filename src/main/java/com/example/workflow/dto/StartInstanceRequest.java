package com.example.workflow.dto;

import java.util.UUID;

public class StartInstanceRequest {
    public UUID workflowTemplateId;
    public String targetModuleKey;
    public String targetEntityType;
    public UUID targetEntityId;
    public UUID startedBy;
}

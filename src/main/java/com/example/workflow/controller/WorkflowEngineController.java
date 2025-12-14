package com.example.workflow.controller;

import com.example.workflow.dto.FullWorkflowTemplateRequest;
import com.example.workflow.dto.ProcessActionRequest;
import com.example.workflow.dto.StartInstanceRequest;
import com.example.workflow.entity.ApprovalAction;
import com.example.workflow.entity.WorkflowInstance;
import com.example.workflow.entity.WorkflowTemplate;
import com.example.workflow.service.WorkflowEngineService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/workflow/engine")
public class WorkflowEngineController {

    private final WorkflowEngineService engine;

    public WorkflowEngineController(WorkflowEngineService engine) {
        this.engine = engine;
    }

    // Create template + steps + approvers in one request
    @PostMapping("/templates/full")
    public WorkflowTemplate createFullTemplate(@RequestBody FullWorkflowTemplateRequest req) {
        return engine.createFullTemplate(req);
    }

    // Start an instance (auto creates step instances and sets first step IN_PROGRESS)
    @PostMapping("/instances/start")
    public WorkflowInstance startInstance(@RequestBody StartInstanceRequest req) {
        return engine.startInstance(req);
    }

    // Process an approval action (approve/reject)
    @PostMapping("/actions/process")
    public ApprovalAction processAction(@RequestBody ProcessActionRequest req) {
        return engine.processAction(req);
    }
}

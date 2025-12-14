package com.example.workflow.service;

import com.example.workflow.dto.FullWorkflowTemplateRequest;
import com.example.workflow.dto.ProcessActionRequest;
import com.example.workflow.dto.StartInstanceRequest;
import com.example.workflow.entity.*;
import com.example.workflow.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class WorkflowEngineService {

    private final WorkflowTemplateRepository templateRepo;
    private final WorkflowStepTemplateRepository stepTemplateRepo;
    private final WorkflowStepApproverTemplateRepository approverTemplateRepo;
    private final WorkflowInstanceRepository instanceRepo;
    private final WorkflowStepInstanceRepository stepInstanceRepo;
    private final ApprovalActionRepository actionRepo;

    public WorkflowEngineService(
            WorkflowTemplateRepository templateRepo,
            WorkflowStepTemplateRepository stepTemplateRepo,
            WorkflowStepApproverTemplateRepository approverTemplateRepo,
            WorkflowInstanceRepository instanceRepo,
            WorkflowStepInstanceRepository stepInstanceRepo,
            ApprovalActionRepository actionRepo
    ) {
        this.templateRepo = templateRepo;
        this.stepTemplateRepo = stepTemplateRepo;
        this.approverTemplateRepo = approverTemplateRepo;
        this.instanceRepo = instanceRepo;
        this.stepInstanceRepo = stepInstanceRepo;
        this.actionRepo = actionRepo;
    }

    // ------------------------------------------------------------
    // CREATE FULL TEMPLATE (templates + steps + approvers in one go)
    // ------------------------------------------------------------
    @Transactional
    public WorkflowTemplate createFullTemplate(FullWorkflowTemplateRequest req) {

        WorkflowTemplate t = new WorkflowTemplate();
        Date now = new Date();

        t.setName(req.name);
        t.setDescription(req.description);
        t.setDepartmentId(req.departmentId);
        t.setModuleKey(req.moduleKey);
        t.setApprovalMode(req.approvalMode);
        t.setIsDefault(Boolean.TRUE.equals(req.isDefault));
        t.setIsActive(req.isActive == null ? true : req.isActive);
        t.setVersion(req.version == null ? 1 : req.version);
        t.setCreatedBy(req.createdBy);
        t.setCreatedAt(now);
        t.setUpdatedAt(now);

        t = templateRepo.save(t);

        if (req.steps != null) {
            for (FullWorkflowTemplateRequest.StepDto s : req.steps) {

                WorkflowStepTemplate st = new WorkflowStepTemplate();
                st.setWorkflowTemplateId(t.getId());
                st.setStepOrder(s.stepOrder);
                st.setName(s.name);
                st.setDescription(s.description);
                st.setApprovalRule(s.approvalRule);
                st.setRequiredCount(s.requiredCount);
                st.setSlaHours(s.slaHours);
                st.setIsOptional(Boolean.TRUE.equals(s.isOptional));
                st.setCreatedAt(now);
                st.setUpdatedAt(now);

                st = stepTemplateRepo.save(st);

                if (s.approvers != null) {
                    for (FullWorkflowTemplateRequest.ApproverDto a : s.approvers) {

                        WorkflowStepApproverTemplate ap = new WorkflowStepApproverTemplate();
                        ap.setStepTemplateId(st.getId());
                        ap.setApproverType(a.approverType);
                        ap.setApproverRefId(a.approverRefId);
                        ap.setDynamicKey(a.dynamicKey);
                        ap.setIsMandatory(a.isMandatory == null ? true : a.isMandatory);
                        ap.setCreatedAt(now);

                        approverTemplateRepo.save(ap);
                    }
                }
            }
        }

        return t;
    }

    // ------------------------------------------------------------
    // START WORKFLOW INSTANCE
    // ------------------------------------------------------------
    @Transactional
    public WorkflowInstance startInstance(StartInstanceRequest req) {

        WorkflowTemplate template = templateRepo.findById(req.workflowTemplateId)
                .orElseThrow(() -> new RuntimeException("Workflow template not found"));

        Date now = new Date();

        WorkflowInstance workflowInstance = new WorkflowInstance();
        workflowInstance.setWorkflowTemplateId(template.getId());
        workflowInstance.setTargetModuleKey(req.targetModuleKey);
        workflowInstance.setTargetEntityType(req.targetEntityType);
        workflowInstance.setTargetEntityId(req.targetEntityId);
        workflowInstance.setStatus("IN_PROGRESS");
        workflowInstance.setStartedBy(req.startedBy);
        workflowInstance.setStartedAt(now);
        workflowInstance.setCreatedAt(now);
        workflowInstance.setUpdatedAt(now);

        workflowInstance = instanceRepo.save(workflowInstance);

        // Load step templates for this workflow
        List<WorkflowStepTemplate> stepTemplates = stepTemplateRepo.findAll().stream()
                .filter(st -> st.getWorkflowTemplateId().equals(template.getId()))
                .sorted(Comparator.comparingInt(WorkflowStepTemplate::getStepOrder))
                .collect(Collectors.toList());

        // Create step instances
        List<WorkflowStepInstance> createdSteps = new ArrayList<>();

        for (WorkflowStepTemplate st : stepTemplates) {
            WorkflowStepInstance si = new WorkflowStepInstance();
            si.setWorkflowInstanceId(workflowInstance.getId());
            si.setStepTemplateId(st.getId());
            si.setStepOrder(st.getStepOrder());
            si.setStatus("PENDING");
            si.setCreatedAt(now);
            si.setUpdatedAt(now);

            si = stepInstanceRepo.save(si);
            createdSteps.add(si);
        }

        // Set first step to IN_PROGRESS
        if (!createdSteps.isEmpty()) {
            WorkflowStepInstance firstStep = createdSteps.get(0);
            firstStep.setStatus("IN_PROGRESS");
            firstStep.setStartedAt(new Date());
            stepInstanceRepo.save(firstStep);

            workflowInstance.setCurrentStepOrder(firstStep.getStepOrder());
            workflowInstance.setUpdatedAt(new Date());
            instanceRepo.save(workflowInstance);
        }

        return workflowInstance;
    }

    // ------------------------------------------------------------
    // PROCESS APPROVAL ACTION
    // ------------------------------------------------------------
    @Transactional
    public ApprovalAction processAction(ProcessActionRequest req) {

        WorkflowStepInstance stepInstance = stepInstanceRepo.findById(req.workflowStepInstanceId)
                .orElseThrow(() -> new RuntimeException("Step instance not found"));

        Date now = new Date();

        // Record the action
        ApprovalAction action = new ApprovalAction();
        action.setWorkflowStepInstanceId(req.workflowStepInstanceId);
        action.setApproverUserId(req.approverUserId);
        action.setAction(req.action);
        action.setComment(req.comment);
        action.setActedAt(now);

        action = actionRepo.save(action);

        // ---------------- HANDLE REJECTION ----------------
        if ("REJECTED".equalsIgnoreCase(req.action)) {

            stepInstance.setStatus("REJECTED");
            stepInstance.setCompletedAt(now);
            stepInstanceRepo.save(stepInstance);

            WorkflowInstance wi = instanceRepo.findById(stepInstance.getWorkflowInstanceId())
                    .orElseThrow();

            wi.setStatus("REJECTED");
            wi.setCompletedAt(now);
            wi.setUpdatedAt(now);
            instanceRepo.save(wi);

            return action;
        }

        // ---------------- HANDLE APPROVAL ----------------
        if ("APPROVED".equalsIgnoreCase(req.action)) {

            WorkflowStepTemplate stepTemplate =
                    stepTemplateRepo.findById(stepInstance.getStepTemplateId())
                            .orElseThrow();

            String rule = stepTemplate.getApprovalRule() == null ? "ANY" : stepTemplate.getApprovalRule();

            List<ApprovalAction> actionsForStep = actionRepo.findAll().stream()
                    .filter(a -> a.getWorkflowStepInstanceId().equals(stepInstance.getId()))
                    .collect(Collectors.toList());

            long approvedCount = actionsForStep.stream()
                    .filter(a -> "APPROVED".equalsIgnoreCase(a.getAction()))
                    .map(ApprovalAction::getApproverUserId)
                    .distinct()
                    .count();

            boolean stepApproved = false;

            if ("ANY".equals(rule)) {
                stepApproved = approvedCount >= 1;
            } else if ("ALL".equals(rule)) {
                long totalApprovers = approverTemplateRepo.findAll().stream()
                        .filter(a -> a.getStepTemplateId().equals(stepTemplate.getId()))
                        .count();
                stepApproved = approvedCount >= totalApprovers && totalApprovers > 0;
            } else if ("N_OF_M".equals(rule)) {
                int required = stepTemplate.getRequiredCount() == null ? 1 : stepTemplate.getRequiredCount();
                stepApproved = approvedCount >= required;
            }

            if (stepApproved) {

                stepInstance.setStatus("APPROVED");
                stepInstance.setCompletedAt(now);
                stepInstanceRepo.save(stepInstance);

                WorkflowInstance wi = instanceRepo.findById(stepInstance.getWorkflowInstanceId())
                        .orElseThrow();

                List<WorkflowStepInstance> allSteps = stepInstanceRepo.findAll().stream()
                        .filter(s -> s.getWorkflowInstanceId().equals(wi.getId()))
                        .sorted(Comparator.comparingInt(WorkflowStepInstance::getStepOrder))
                        .collect(Collectors.toList());

                int currentOrder = stepInstance.getStepOrder();
                Optional<WorkflowStepInstance> nextOpt =
                        allSteps.stream()
                                .filter(s -> s.getStepOrder() > currentOrder)
                                .findFirst();

                if (nextOpt.isPresent()) {
                    WorkflowStepInstance next = nextOpt.get();
                    next.setStatus("IN_PROGRESS");
                    next.setStartedAt(now);
                    stepInstanceRepo.save(next);

                    wi.setCurrentStepOrder(next.getStepOrder());
                    wi.setUpdatedAt(now);
                    instanceRepo.save(wi);

                } else {
                    wi.setStatus("APPROVED");
                    wi.setCompletedAt(now);
                    wi.setUpdatedAt(now);
                    instanceRepo.save(wi);
                }
            }
        }

        return action;
    }
}

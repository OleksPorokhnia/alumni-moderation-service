package com.alex.project.dto;

import com.alex.project.enums.OperationType;
import com.alex.project.enums.Status;
import com.alex.project.enums.TargetType;

public class ModerationRequestDto {
    private TargetType targetType;
    private OperationType operationType;
    private ChangesDto changes;
    private Status status;
    private String rejectionReason;

    public ModerationRequestDto(TargetType targetType, OperationType operationType, ChangesDto changes, Status status, String rejectionReason) {
        this.targetType = targetType;
        this.operationType = operationType;
        this.changes = changes;
        this.status = status;
        this.rejectionReason = rejectionReason;
    }

    public ModerationRequestDto() {
    }

    public TargetType getTargetType() {
        return targetType;
    }

    public void setTargetType(TargetType targetType) {
        this.targetType = targetType;
    }

    public OperationType getOperationType() {
        return operationType;
    }

    public void setOperationType(OperationType operationType) {
        this.operationType = operationType;
    }

    public ChangesDto getChanges() {
        return changes;
    }

    public void setChanges(ChangesDto changes) {
        this.changes = changes;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }
}

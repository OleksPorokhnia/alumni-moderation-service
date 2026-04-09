package com.alex.project.entity;

import com.alex.project.dto.ChangesDto;
import com.alex.project.enums.OperationType;
import com.alex.project.enums.Status;
import com.alex.project.enums.TargetType;
import com.alex.project.utils.ChangesDtoConverter;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "moderation_requests")
public class ModerationRequests {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "target_type")
    @Enumerated(EnumType.STRING)
    private TargetType targetType;

    @Column(name = "operation_type")
    @Enumerated(EnumType.STRING)
    private OperationType operationType;


    @Convert(converter = ChangesDtoConverter.class)
    @Column(name = "changes", columnDefinition = "jsonb")
    private ChangesDto changes;

    @Convert(converter = ChangesDtoConverter.class)
    @Column(name = "old_state", columnDefinition = "jsonb")
    private ChangesDto oldState;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(name = "rejection_reason")
    private String rejectionReason;

    @Column(name = "moderator")
    private String moderator;


    private LocalDateTime created_at;

    private LocalDateTime updated_at;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getModerator() {
        return moderator;
    }

    public void setModerator(String moderator) {
        this.moderator = moderator;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    public LocalDateTime getUpdated_at() {
        return updated_at;
    }

    public void setUpdated_at(LocalDateTime updated_at) {
        this.updated_at = updated_at;
    }

    public ChangesDto getOldState() {
        return oldState;
    }

    public void setOldState(ChangesDto oldState) {
        this.oldState = oldState;
    }
}

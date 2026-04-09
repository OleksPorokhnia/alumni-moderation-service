package com.alex.project.service;

import com.alex.project.dto.ModerationRequestDto;
import com.alex.project.dto.ProfileChangesDto;
import com.alex.project.entity.ModerationRequests;
import com.alex.project.enums.Status;
import com.alex.project.enums.TargetType;
import com.alex.project.repository.ModerationRequestRepository;
import com.alex.project.utils.ProfileMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response;

import java.time.LocalDateTime;

@ApplicationScoped
public class ModerationRequestService {

    @Inject
    ModerationRequestRepository moderationRequestRepository;

    @Inject
    ProfileMapper profileMapper;

    @Transactional
    public Response createModerationRequest(ModerationRequestDto moderationRequestDto) {
        ModerationRequests moderationRequests = new ModerationRequests();

        moderationRequests.setStatus(Status.PENDING);
        moderationRequests.setTargetType(moderationRequestDto.getTargetType());
        moderationRequests.setOperationType(moderationRequestDto.getOperationType());
        moderationRequests.setChanges(moderationRequestDto.getChanges());
        moderationRequests.setCreated_at(LocalDateTime.now());

        moderationRequestRepository.persist(moderationRequests);

        return Response.ok().build();
    }

    @Transactional
    public void acceptChanges(Long moderationRequestId, String moderatorName) {
        ModerationRequests moderationRequests
                = moderationRequestRepository.findById(moderationRequestId);

        moderationRequests.setStatus(Status.APPROVED);
        moderationRequests.setModerator(moderatorName);
        moderationRequests.setUpdated_at(LocalDateTime.now());

        if(moderationRequests.getTargetType() == TargetType.PROFILE) {
            ProfileChangesDto profileChangesDto = (ProfileChangesDto) moderationRequests.getChanges();
            ProfileChangesDto oldState = (ProfileChangesDto) moderationRequests.getOldState();

            profileMapper.updateProfileFromDto(profileChangesDto, oldState);
        }else if(moderationRequests.getTargetType() == TargetType.POST){
            //post notification sending
        }

        moderationRequestRepository.persist(moderationRequests);
    }

    @Transactional
    public void rejectChanges(Long moderationRequestId, String moderatorName, String reason) {
        ModerationRequests moderationRequests
                = moderationRequestRepository.findById(moderationRequestId);

        moderationRequests.setStatus(Status.REJECTED);
        moderationRequests.setRejectionReason(reason);
        moderationRequests.setModerator(moderatorName);
        moderationRequests.setUpdated_at(LocalDateTime.now());

        if(moderationRequests.getTargetType() == TargetType.PROFILE) {
            ProfileChangesDto profileChangesDto = (ProfileChangesDto) moderationRequests.getChanges();
            String name = profileChangesDto.getName();
        }else if(moderationRequests.getTargetType() == TargetType.POST){
            //post notification sending
        }

        moderationRequestRepository.persist(moderationRequests);
    }
}

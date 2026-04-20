package com.alex.project.service;

import com.alex.project.controller.UserServiceClient;
import com.alex.project.dto.ModerationRequestDto;
import com.alex.project.dto.ProfileDto;
import com.alex.project.entity.ModerationRequests;
import com.alex.project.enums.Status;
import com.alex.project.enums.TargetType;
import com.alex.project.repository.ModerationRequestRepository;
import com.alex.project.utils.ProfileMapper;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.time.LocalDateTime;
import java.util.List;

@ApplicationScoped
public class ModerationRequestService {

    @Inject
    ModerationRequestRepository moderationRequestRepository;

    @Inject
    ProfileMapper profileMapper;

    @RestClient
    UserServiceClient userServiceClient;


    public List<ModerationRequests> getAllModerationRequests() {
        return moderationRequestRepository.findAll().list();
    }

    public List<ModerationRequests> getAllPendingModerationRequests(){ return moderationRequestRepository.find("status", Status.PENDING).stream().toList();}

    @Transactional
    public void createModerationRequest(ModerationRequestDto moderationRequestDto) {
        ModerationRequests moderationRequests = new ModerationRequests();

        moderationRequests.setStatus(Status.PENDING);
        moderationRequests.setTargetType(moderationRequestDto.getTargetType());
        moderationRequests.setOperationType(moderationRequestDto.getOperationType());
        moderationRequests.setChanges(moderationRequestDto.getChanges());
        moderationRequests.setCreated_at(LocalDateTime.now());

        moderationRequestRepository.persist(moderationRequests);
    }

    @Transactional
    public void acceptChanges(Long moderationRequestId, String moderatorName) {
        ModerationRequests moderationRequests
                = moderationRequestRepository.findById(moderationRequestId);

        moderationRequests.setStatus(Status.APPROVED);
        moderationRequests.setModerator(moderatorName);
        moderationRequests.setUpdated_at(LocalDateTime.now());

        moderationRequestRepository.persist(moderationRequests);

        if(moderationRequests.getTargetType() == TargetType.PROFILE) {
            ProfileDto profileDto = (ProfileDto) moderationRequests.getChanges();
            if(moderationRequests.getOldState() != null){
                ProfileDto oldState = (ProfileDto) moderationRequests.getOldState();

                profileMapper.updateProfileFromDto(profileDto, oldState);
            }

            userServiceClient.acceptChanges(profileDto);
        }else if(moderationRequests.getTargetType() == TargetType.POST){
            //post notification sending
        }
    }

    @Transactional
    public void rejectChanges(Long moderationRequestId, String moderatorName, String reason) {
        ModerationRequests moderationRequests
                = moderationRequestRepository.findById(moderationRequestId);

        moderationRequests.setStatus(Status.REJECTED);
        moderationRequests.setRejectionReason(reason);
        moderationRequests.setModerator(moderatorName);
        moderationRequests.setUpdated_at(LocalDateTime.now());

        moderationRequestRepository.persist(moderationRequests);

        if(moderationRequests.getTargetType() == TargetType.PROFILE) {
            ProfileDto profileDto = (ProfileDto) moderationRequests.getChanges();
            String name = profileDto.getName();
        }else if(moderationRequests.getTargetType() == TargetType.POST){
            //post notification sending
        }


    }
}

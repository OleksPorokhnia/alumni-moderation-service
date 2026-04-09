package com.alex.project.controller;

import com.alex.project.dto.ModerationRequestDto;
import com.alex.project.dto.ProfileChangesDto;
import com.alex.project.enums.TargetType;
import com.alex.project.service.ModerationRequestService;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;

@Path("internal/moderationProfiles")
@ApplicationScoped
public class ModerationRequestController {

    @Inject
    ModerationRequestService moderationRequestService;

    @POST
    public void moderationRequest(ModerationRequestDto dto) {
        moderationRequestService.createModerationRequest(dto);
    }

    @POST
    @Path("/photo")
    public void photoModerationRequest(String photoKey){

    }
}

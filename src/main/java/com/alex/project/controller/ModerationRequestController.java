package com.alex.project.controller;

import com.alex.project.dto.ModerationRequestDto;
import com.alex.project.service.ModerationRequestService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;

@Path("internal/moderationProfiles")
@ApplicationScoped
public class ModerationRequestController {

    @Inject
    ModerationRequestService moderationRequestService;

    @POST
    public void moderationRequest(ModerationRequestDto dto) {
        moderationRequestService.createModerationRequest(dto);
    }

    @GET
    @Path("/allRequest")
    public Response getModerationRequests() {
        return Response.ok(moderationRequestService.getAllModerationRequests()).build();
    }
}

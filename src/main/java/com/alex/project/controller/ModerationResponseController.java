package com.alex.project.controller;

import com.alex.project.entity.ModerationRequests;
import com.alex.project.service.ModerationRequestService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;

@Path("/moderationResponse")
@ApplicationScoped
public class ModerationResponseController {

    @Inject
    ModerationRequestService moderationRequestService;

    @Path("{moderationId}/accept")
    @POST
    public Response accept(@PathParam("moderationId")Long moderationId, @HeaderParam("X-USER-EMAIL") String email) {
        moderationRequestService.acceptChanges(moderationId, email);

        return Response.ok().build();
    }
}

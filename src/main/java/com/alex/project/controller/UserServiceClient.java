package com.alex.project.controller;


import com.alex.project.dto.PostChangesDto;
import com.alex.project.dto.ProfileDto;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@Path("/internal/profiles")
@RegisterRestClient(configKey = "user-service")
public interface UserServiceClient {

    @POST
    @Path("/accept")
    Response acceptChanges(ProfileDto request);
}

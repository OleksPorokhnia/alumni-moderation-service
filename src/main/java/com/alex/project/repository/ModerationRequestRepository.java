package com.alex.project.repository;

import com.alex.project.entity.ModerationRequests;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ModerationRequestRepository implements PanacheRepository<ModerationRequests> {
    public Optional<ModerationRequests> findById(String id) {return find("id", id).firstResultOptional();}

}

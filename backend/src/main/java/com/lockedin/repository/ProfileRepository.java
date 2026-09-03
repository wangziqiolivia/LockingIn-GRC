package com.lockedin.repository;

import java.util.List;
import java.util.Optional;

import com.lockedin.model.MatchStatus;
import com.lockedin.model.Profile;
import com.lockedin.model.Role;

public interface ProfileRepository{

    List<Profile> findAll();

    List<Profile> findByRoleAndSubject(Role role, String subject);

    Optional<Profile> findById(String id);

    Profile save(Profile profile);

    void updateStatus(String id, MatchStatus status);
}

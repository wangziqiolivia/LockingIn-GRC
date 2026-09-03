package com.lockedin.dto;

import com.lockedin.model.MatchStatus;
import com.lockedin.model.Profile;
import com.lockedin.model.Role;
import lombok.Getter;

import java.util.List;

@Getter
public class ProfileResponse {
    private String id;
    private String name;
    private Role role;
    private List<String> subjects;
    private String availability;
    private String bio;
    private MatchStatus status;

     public static ProfileResponse fromProfile(Profile profile) {
        ProfileResponse response = new ProfileResponse();
        response.id = profile.getId();
        response.name = profile.getName();
        response.role = profile.getRole();
        response.subjects = profile.getSubjects();
        response.availability = profile.getAvailability();
        response.bio = profile.getBio();
        response.status = profile.getStatus();
        return response;
    }
}
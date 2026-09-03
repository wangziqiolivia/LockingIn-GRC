package com.lockedin.model;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Profile {

    private String id;
    private String name;
    private String email;
    private Role role;
    private List<String> subjects;
    private String availability;
    private String bio;
    private MatchStatus status;
}
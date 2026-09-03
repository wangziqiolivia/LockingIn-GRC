package com.lockedin.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

import jakarta.validation.constraints.Email;


@Getter
@Setter
public class ProfileRegistrationRequest {
    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Must be a valid email")
    private String email;

    @NotEmpty(message = "List at least one subject")
    private List<String> subjects;

    @NotBlank(message = "Availability is required")
    private String availability;

    private String bio;

}

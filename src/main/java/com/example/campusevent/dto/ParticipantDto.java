package com.example.campusevent.dto;

import jakarta.validation.constraints.*;

public record ParticipantDto(
        Long id,
        @NotBlank @Size(max = 255) String name,
        @NotBlank @Size(max = 255) @Email String email
) {}

package com.example.campusevent.dto;

import com.example.campusevent.model.RegistrationStatus;
import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;

public record RegistrationDto(
        Long id,
        @NotNull Long eventId,
        @NotNull Long participantId,
        LocalDate registrationDate,
        RegistrationStatus status
) {}

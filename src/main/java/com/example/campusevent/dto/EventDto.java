package com.example.campusevent.dto;

import com.example.campusevent.model.EventStatus;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record EventDto(
        Long id,
        @NotBlank @Size(max = 255) String title,
        @Size(max = 4000) String description,
        @NotBlank @Size(max = 255) String location,
        @NotNull LocalDateTime startDateTime,
        @NotNull LocalDateTime endDateTime,
        @NotNull EventStatus status
) {
    @AssertTrue(message = "La data de fi ha de ser posterior a la d'inici")
    public boolean isDateRangeValid() {
        return startDateTime == null || endDateTime == null || endDateTime.isAfter(startDateTime);
    }
}

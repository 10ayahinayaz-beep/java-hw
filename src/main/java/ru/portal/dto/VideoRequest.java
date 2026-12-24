package ru.portal.dto;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.URL;

public record VideoRequest(
        @NotBlank @Size(max = 255) String title,
        @NotBlank @Size(max = 2048) @URL String url,
        @Positive int durationSeconds
) {}

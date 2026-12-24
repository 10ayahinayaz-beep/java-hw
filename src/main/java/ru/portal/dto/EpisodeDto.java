package ru.portal.dto;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.URL;
import java.io.Serializable;

public record EpisodeDto(
        @Positive int number,
        @NotBlank @Size(max = 255) String title,
        @NotBlank @Size(max = 2048) @URL String audioUrl,
        @Positive int durationSeconds
) implements Serializable {}

package ru.portal.dto;

import java.util.List;
import jakarta.validation.constraints.*;
import jakarta.validation.Valid;

public record PodcastRequest(
        @NotBlank @Size(max = 255) String title,
        @NotNull List<@NotNull @Valid EpisodeDto> episodes
) {}

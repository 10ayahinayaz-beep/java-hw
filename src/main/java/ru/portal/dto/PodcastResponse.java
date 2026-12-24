package ru.portal.dto;

import java.util.List;
import java.io.Serializable;

public record PodcastResponse(
        long id,
        String title,
        List<EpisodeDto> episodes
) implements Serializable {}

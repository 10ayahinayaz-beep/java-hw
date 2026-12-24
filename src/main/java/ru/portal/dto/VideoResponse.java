package ru.portal.dto;

import java.io.Serializable;

public record VideoResponse(
        long id,
        String title,
        String url,
        int durationSeconds
) implements Serializable {}

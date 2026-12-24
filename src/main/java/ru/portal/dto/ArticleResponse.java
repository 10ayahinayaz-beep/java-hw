package ru.portal.dto;

import java.time.LocalDate;
import java.io.Serializable;

public record ArticleResponse(
        long id,
        String title,
        String text,
        String author,
        LocalDate publicationDate
) implements Serializable {}

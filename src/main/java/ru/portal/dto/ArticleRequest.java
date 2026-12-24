package ru.portal.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.*;

public record ArticleRequest(
        @NotBlank @Size(max = 255) String title,
        @NotBlank String text,
        @NotBlank @Size(max = 150) String author,
        @NotNull LocalDate publicationDate
) {}

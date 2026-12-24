package ru.portal.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "articles")
public class Article extends Content {
    @Column(name = "body", columnDefinition = "text", nullable = false)
    private String text;

    @Column(nullable = false)
    private String author;

    @Column(nullable = false)
    private LocalDate publicationDate;

    public void update(String title, String text, String author, LocalDate publicationDate) {
        this.title = title;
        this.text = text;
        this.author = author;
        this.publicationDate = publicationDate;
    }

    public String getText() {
        return text;
    }

    public String getAuthor() {
        return author;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }
}

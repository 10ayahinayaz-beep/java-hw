package ru.portal.domain;

import jakarta.persistence.*;

@MappedSuperclass
public abstract class Content {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    protected String title;

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}

package ru.portal.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "videos")
public class Video extends Content {
    @Column(nullable = false)
    private String url;

    @Column(nullable = false)
    private int durationSeconds;

    public void update(String title, String url, int durationSeconds) {
        this.title = title;
        this.url = url;
        this.durationSeconds = durationSeconds;
    }

    public String getUrl() {
        return url;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }
}

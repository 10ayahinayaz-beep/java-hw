package ru.portal.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "episodes")
public class Episode extends Content {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "podcast_id")
    private Podcast podcast;

    protected Episode() {}

    public Episode(Podcast podcast, int number, String title, String audioUrl, int durationSeconds) {
        this.podcast = podcast;
        this.number = number;
        this.title = title;
        this.audioUrl = audioUrl;
        this.durationSeconds = durationSeconds;
    }

    @Column(nullable = false)
    private int number;

    @Column(nullable = false)
    private String audioUrl;

    @Column(nullable = false)
    private int durationSeconds;

    public int getNumber() {
        return number;
    }

    public String getAudioUrl() {
        return audioUrl;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }
}

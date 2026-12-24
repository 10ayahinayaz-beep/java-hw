package ru.portal.domain;

import jakarta.persistence.*;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "podcasts")
public class Podcast extends Content {
    @OneToMany(mappedBy = "podcast", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("number ASC")
    private List<Episode> episodes = new ArrayList<>();

    public void update(String title) {
        this.title = title;
    }

    public List<Episode> getEpisodes() {
        return episodes;
    }
}

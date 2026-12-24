package ru.portal.service;

import java.util.Comparator;
import java.util.HashSet;
import ru.portal.domain.Episode;
import ru.portal.dto.EpisodeDto;
import org.springframework.stereotype.Service;
import ru.portal.domain.Podcast;
import ru.portal.dto.PodcastRequest;
import ru.portal.dto.PodcastResponse;
import ru.portal.repository.PodcastRepository;

@Service
public class PodcastService extends ContentService<Podcast, PodcastRequest, PodcastResponse> {
    public PodcastService(PodcastRepository repository) {
        super(repository, "podcasts");
    }

    @Override
    protected Podcast newEntity() {
        return new Podcast();
    }

    @Override
    protected void apply(Podcast entity, PodcastRequest input) {
        var numbers = new HashSet<Integer>();
        for (EpisodeDto episode : input.episodes()) {
            if (!numbers.add(episode.number())) {
                throw new InvalidContent("Номер эпизода повторяется: " + episode.number());
            }
        }
        entity.getEpisodes().clear();
        input.episodes().stream()
                .sorted(Comparator.comparingInt(EpisodeDto::number))
                .map(e -> new Episode(entity, e.number(), e.title(), e.audioUrl(), e.durationSeconds()))
                .forEach(entity.getEpisodes()::add);
        entity.update(input.title());
    }

    @Override
    protected PodcastResponse response(Podcast entity) {
        var episodes = entity.getEpisodes().stream()
                .map(e -> new EpisodeDto(e.getNumber(), e.getTitle(), e.getAudioUrl(), e.getDurationSeconds()))
                .toList();
        return new PodcastResponse(entity.getId(), entity.getTitle(),
                episodes);
    }
}

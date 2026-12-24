package ru.portal;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;
import ru.portal.domain.*;
import ru.portal.dto.*;
import ru.portal.repository.*;
import ru.portal.service.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ContentServiceTest {
    private final PodcastRepository podcasts = mock(PodcastRepository.class);
    private final PodcastService service = new PodcastService(podcasts);
    private final EpisodeDto first = new EpisodeDto(1, "Начало", "https://example.org/1.mp3", 45);
    private final EpisodeDto second = new EpisodeDto(2, "Финал", "https://example.org/2.mp3", 62);

    @Test
    void createsArticleWithGeneratedId() {
        var articles = mock(ArticleRepository.class);
        when(articles.save(any())).thenAnswer(call -> withId(call.getArgument(0, Article.class)));
        var date = LocalDate.of(2026, 12, 1);
        var result = new ArticleService(articles).create(new ArticleRequest("Java", "Текст", "Аяз", date));
        assertEquals(new ArticleResponse(1, "Java", "Текст", "Аяз", date), result);
    }

    @Test
    void updatesVideoFields() {
        var videos = mock(VideoRepository.class);
        when(videos.findById(1L)).thenReturn(Optional.of(withId(new Video())));
        var result = new VideoService(videos).update(1, new VideoRequest("Видео", "https://example.org/v", 35));
        assertEquals(new VideoResponse(1, "Видео", "https://example.org/v", 35), result);
    }

    @Test
    void sortsEpisodesAndReplacesOldOnes() {
        var podcast = withId(new Podcast());
        when(podcasts.findById(1L)).thenReturn(Optional.of(podcast));
        service.update(1, new PodcastRequest("Шоу", List.of(second, first)));
        assertEquals(List.of(first, second), service.get(1).episodes());
        service.update(1, new PodcastRequest("Шоу", List.of(second)));
        assertEquals(List.of(second), service.get(1).episodes());
    }

    @Test
    void rejectsDuplicateNumbersBeforeSaving() {
        var duplicate = new EpisodeDto(1, "Дубль", "https://example.org/d", 20);
        assertThrows(InvalidContent.class,
                () -> service.create(new PodcastRequest("Шоу", List.of(first, duplicate))));
        verifyNoInteractions(podcasts);
    }

    @Test
    void rejectsMissingContent() {
        when(podcasts.findById(2L)).thenReturn(Optional.empty());
        assertThrows(ContentNotFound.class, () -> service.get(2));
        assertThrows(ContentNotFound.class, () -> service.update(2, new PodcastRequest("Шоу", List.of())));
        assertThrows(ContentNotFound.class, () -> service.delete(2));
        verify(podcasts, never()).delete(any());
    }

    @Test
    void deletesExistingPodcast() {
        var podcast = withId(new Podcast());
        when(podcasts.findById(1L)).thenReturn(Optional.of(podcast));
        service.delete(1);
        verify(podcasts).delete(podcast);
    }

    private <T extends Content> T withId(T entity) {
        ReflectionTestUtils.setField(entity, "id", 1L);
        return entity;
    }
}

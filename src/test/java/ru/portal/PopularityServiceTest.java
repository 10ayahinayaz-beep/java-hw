package ru.portal;

import java.time.*;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import ru.portal.service.PopularityService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class PopularityServiceTest {
    private final StringRedisTemplate redis = mock(StringRedisTemplate.class);
    private final ZSetOperations<String, String> scores = mock(ZSetOperations.class);
    private final PopularityService service = new PopularityService(redis,
            Clock.fixed(Instant.ofEpochSecond(3600), ZoneOffset.UTC));

    PopularityServiceTest() {
        when(redis.opsForZSet()).thenReturn(scores);
    }

    @Test
    void separatesTypesInTheSameHourAndExpiresStats() {
        service.recordView("videos", 3);
        service.recordView("articles", 3);
        verify(scores).incrementScore("views:1", "videos:3", 1);
        verify(scores).incrementScore("views:1", "articles:3", 1);
        verify(redis, times(2)).expire("views:1", Duration.ofHours(2));
    }

    @Test
    void readsTenHighestScores() {
        when(scores.reverseRangeWithScores("views:1", 0, 9))
                .thenReturn(Set.of(ZSetOperations.TypedTuple.of("videos:3", 5.0)));
        assertEquals(List.of(new PopularityService.Rank("videos", 3, 5)), service.top());
    }

    @Test
    void removesDeletedContent() {
        service.remove("podcasts", 7);
        verify(scores).remove("views:1", "podcasts:7");
    }
}

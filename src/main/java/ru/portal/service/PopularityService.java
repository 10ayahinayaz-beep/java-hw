package ru.portal.service;

import java.time.Clock;
import java.time.Duration;
import java.util.List;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class PopularityService {
    private final StringRedisTemplate redis;
    private final Clock clock;

    public PopularityService(StringRedisTemplate redis, Clock clock) {
        this.redis = redis;
        this.clock = clock;
    }

    private String hourKey() {
        return "views:" + clock.instant().getEpochSecond() / 3600;
    }

    public void recordView(String kind, long id) {
        String key = hourKey();
        redis.opsForZSet().incrementScore(key, kind + ":" + id, 1);
        redis.expire(key, Duration.ofHours(2));
    }

    public void remove(String kind, long id) {
        redis.opsForZSet().remove(hourKey(), kind + ":" + id);
    }

    public List<Rank> top() {
        var entries = redis.opsForZSet().reverseRangeWithScores(hourKey(), 0, 9);
        if (entries == null) {
            return List.of();
        }
        return entries.stream().map(entry -> {
            String[] parts = entry.getValue().split(":");
            return new Rank(parts[0], Long.parseLong(parts[1]), entry.getScore().longValue());
        }).toList();
    }

    public record Rank(String type, long id, long views) {}
}

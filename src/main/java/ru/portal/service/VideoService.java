package ru.portal.service;

import org.springframework.stereotype.Service;
import ru.portal.domain.Video;
import ru.portal.dto.VideoRequest;
import ru.portal.dto.VideoResponse;
import ru.portal.repository.VideoRepository;

@Service
public class VideoService extends ContentService<Video, VideoRequest, VideoResponse> {
    public VideoService(VideoRepository repository) {
        super(repository, "videos");
    }

    @Override
    protected Video newEntity() {
        return new Video();
    }

    @Override
    protected void apply(Video entity, VideoRequest input) {
        entity.update(input.title(), input.url(), input.durationSeconds());
    }

    @Override
    protected VideoResponse response(Video entity) {
        return new VideoResponse(entity.getId(), entity.getTitle(),
                entity.getUrl(), entity.getDurationSeconds());
    }
}

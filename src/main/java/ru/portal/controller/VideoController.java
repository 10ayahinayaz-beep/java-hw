package ru.portal.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.portal.dto.VideoRequest;
import ru.portal.dto.VideoResponse;
import ru.portal.service.VideoService;
import ru.portal.service.PopularityService;

@RestController
@RequestMapping("/api/videos")
public class VideoController extends ContentController<VideoRequest, VideoResponse> {
    public VideoController(VideoService service, PopularityService popularity) {
        super(service, popularity);
    }
}

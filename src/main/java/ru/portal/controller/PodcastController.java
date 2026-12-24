package ru.portal.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.portal.dto.PodcastRequest;
import ru.portal.dto.PodcastResponse;
import ru.portal.service.PodcastService;
import ru.portal.service.PopularityService;

@RestController
@RequestMapping("/api/podcasts")
public class PodcastController extends ContentController<PodcastRequest, PodcastResponse> {
    public PodcastController(PodcastService service, PopularityService popularity) {
        super(service, popularity);
    }
}

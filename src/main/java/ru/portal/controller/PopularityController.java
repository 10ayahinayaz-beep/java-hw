package ru.portal.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.portal.service.PopularityService;

@RestController
public class PopularityController {
    private final PopularityService popularity;

    public PopularityController(PopularityService popularity) {
        this.popularity = popularity;
    }

    @GetMapping("/api/popular")
    public List<PopularityService.Rank> top() {
        return popularity.top();
    }
}

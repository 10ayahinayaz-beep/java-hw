package ru.portal.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.portal.dto.ArticleRequest;
import ru.portal.dto.ArticleResponse;
import ru.portal.service.ArticleService;
import ru.portal.service.PopularityService;

@RestController
@RequestMapping("/api/articles")
public class ArticleController extends ContentController<ArticleRequest, ArticleResponse> {
    public ArticleController(ArticleService service, PopularityService popularity) {
        super(service, popularity);
    }
}

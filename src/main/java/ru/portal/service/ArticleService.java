package ru.portal.service;

import org.springframework.stereotype.Service;
import ru.portal.domain.Article;
import ru.portal.dto.ArticleRequest;
import ru.portal.dto.ArticleResponse;
import ru.portal.repository.ArticleRepository;

@Service
public class ArticleService extends ContentService<Article, ArticleRequest, ArticleResponse> {
    public ArticleService(ArticleRepository repository) {
        super(repository, "articles");
    }

    @Override
    protected Article newEntity() {
        return new Article();
    }

    @Override
    protected void apply(Article entity, ArticleRequest input) {
        entity.update(input.title(), input.text(), input.author(), input.publicationDate());
    }

    @Override
    protected ArticleResponse response(Article entity) {
        return new ArticleResponse(entity.getId(), entity.getTitle(),
                entity.getText(), entity.getAuthor(), entity.getPublicationDate());
    }
}

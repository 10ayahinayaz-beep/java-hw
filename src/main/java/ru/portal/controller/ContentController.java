package ru.portal.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.portal.service.ContentService;
import ru.portal.service.PopularityService;

public abstract class ContentController<I, O> {
    private final ContentService<?, I, O> service;
    private final PopularityService popularity;

    protected ContentController(ContentService<?, I, O> service, PopularityService popularity) {
        this.service = service;
        this.popularity = popularity;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public O create(@Valid @RequestBody I input) {
        return service.create(input);
    }

    @GetMapping
    public List<O> list() {
        return service.list();
    }

    @GetMapping("/{id}")
    public O get(@Positive @PathVariable long id) {
        O result = service.get(id);
        popularity.recordView(service.kind(), id);
        return result;
    }

    @PutMapping("/{id}")
    public O update(@Positive @PathVariable long id, @Valid @RequestBody I input) {
        return service.update(id, input);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@Positive @PathVariable long id) {
        service.delete(id);
        popularity.remove(service.kind(), id);
    }
}

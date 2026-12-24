package ru.portal.service;

import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import ru.portal.domain.Content;

@Transactional(readOnly = true)
public abstract class ContentService<E extends Content, I, O> {
    private static final String KEY = "#root.target.kind() + ':' + #p0";
    private final JpaRepository<E, Long> repository;
    private final String kind;

    protected ContentService(JpaRepository<E, Long> repository, String kind) {
        this.repository = repository;
        this.kind = kind;
    }

    public String kind() {
        return kind;
    }

    protected abstract E newEntity();
    protected abstract void apply(E entity, I input);
    protected abstract O response(E entity);

    @Transactional
    public O create(I input) {
        E entity = newEntity();
        apply(entity, input);
        return response(repository.save(entity));
    }

    public List<O> list() {
        return repository.findAll(Sort.by("id")).stream().map(this::response).toList();
    }

    @Cacheable(cacheNames = "content", key = KEY)
    public O get(long id) {
        return response(require(id));
    }

    @Transactional
    @CacheEvict(cacheNames = "content", key = KEY)
    public O update(long id, I input) {
        E entity = require(id);
        apply(entity, input);
        return response(entity);
    }

    @Transactional
    @CacheEvict(cacheNames = "content", key = KEY)
    public void delete(long id) {
        repository.delete(require(id));
    }

    private E require(long id) {
        return repository.findById(id).orElseThrow(() -> new ContentNotFound(kind, id));
    }
}

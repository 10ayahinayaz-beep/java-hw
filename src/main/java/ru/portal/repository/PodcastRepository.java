package ru.portal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.portal.domain.Podcast;

public interface PodcastRepository extends JpaRepository<Podcast, Long> {}

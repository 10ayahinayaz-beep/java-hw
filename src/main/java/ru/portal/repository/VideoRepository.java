package ru.portal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.portal.domain.Video;

public interface VideoRepository extends JpaRepository<Video, Long> {}

package com.audienceiq.event;

import java.time.Instant;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<ViewEvent, Long> {
    List<ViewEvent> findByViewedAtGreaterThanEqualAndViewedAtLessThan(Instant start, Instant end);
    List<ViewEvent> findByViewedAtGreaterThanEqualAndViewedAtLessThanAndPlatform(Instant start, Instant end, Platform platform);
}

package com.audienceiq.event;
import java.time.Instant;

public record EventResponse(Long id, String sourceEventId, String viewerId, String contentTitle,
                            Platform platform, String region, Instant viewedAt, int watchSeconds) {
    public static EventResponse from(ViewEvent e) {
        return new EventResponse(e.getId(),e.getSourceEventId(),e.getViewerId(),e.getContentTitle(),
                e.getPlatform(),e.getRegion(),e.getViewedAt(),e.getWatchSeconds());
    }
}

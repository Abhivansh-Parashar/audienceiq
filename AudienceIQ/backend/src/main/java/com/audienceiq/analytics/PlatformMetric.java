package com.audienceiq.analytics;

import com.audienceiq.event.Platform;

public record PlatformMetric (
        Platform platform,
        long totalEvents,
        long uniqueViewers,
        long watchSeconds
){ }

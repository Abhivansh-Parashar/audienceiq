package com.audienceiq.analytics;
import java.time.LocalDate;
public record DailyMetric(LocalDate date,long totalEvents,long watchSeconds) {}

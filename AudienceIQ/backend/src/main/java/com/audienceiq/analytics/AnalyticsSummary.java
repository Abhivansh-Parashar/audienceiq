package com.audienceiq.analytics;
import java.time.LocalDate;
public record AnalyticsSummary(LocalDate from,LocalDate to,long totalEvents,long uniqueViewers,long watchSeconds) {}

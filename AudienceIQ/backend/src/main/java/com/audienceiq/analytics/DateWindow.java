package com.audienceiq.analytics;
import java.time.*;
import java.time.temporal.ChronoUnit;

public record DateWindow(LocalDate from, LocalDate to) {
    public DateWindow {
        if(from==null || to==null || to.isBefore(from) || ChronoUnit.DAYS.between(from,to)>90)
            throw new IllegalArgumentException("Choose an inclusive date range of at most 91 days");
    }
    public Instant start(){return from.atStartOfDay(ZoneOffset.UTC).toInstant();}
    public Instant endExclusive(){return to.plusDays(1).atStartOfDay(ZoneOffset.UTC).toInstant();}
}

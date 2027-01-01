package com.audienceiq.analytics;
import org.junit.jupiter.api.Test;
import java.time.*;
import static org.junit.jupiter.api.Assertions.*;

class DateWindowTest {
    @Test void usesInclusiveUtcDays(){
        var window=new DateWindow(LocalDate.parse("2026-12-01"),LocalDate.parse("2026-12-02"));
        assertEquals(Instant.parse("2026-12-01T00:00:00Z"),window.start());
        assertEquals(Instant.parse("2026-12-03T00:00:00Z"),window.endExclusive());
    }
    @Test void rejectsReversedDates(){
        assertThrows(IllegalArgumentException.class,()->new DateWindow(LocalDate.parse("2026-12-02"),LocalDate.parse("2026-12-01")));
    }
}

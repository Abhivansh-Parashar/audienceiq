package com.audienceiq.analytics;

import com.audienceiq.event.*;
import java.util.*;
import java.time.LocalDate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly=true)
public class AnalyticsService {
    private final EventRepository repository;
    public AnalyticsService(EventRepository repository){this.repository=repository;}

    public AnalyticsSummary summary(DateWindow window){
        long events=0, seconds=0;
        HashSet<String> ids = new HashSet<>();
        for(Platform platform:Platform.values()){
            List<ViewEvent> rows=repository.findByViewedAtGreaterThanEqualAndViewedAtLessThanAndPlatform(
                    window.start(),window.endExclusive(),platform);
            events+=rows.size();
            seconds+=rows.stream().mapToLong(ViewEvent::getWatchSeconds).sum();
            for(ViewEvent viewEvent : rows){
                ids.add(viewEvent.getViewerId());
            }
        }
        return new AnalyticsSummary(window.from(),window.to(),events,ids.size(),seconds);
    }

    public List<DailyMetric> daily(DateWindow window){
        List<DailyMetric> result=new ArrayList<>();
        for(LocalDate day=window.from();!day.isAfter(window.to());day=day.plusDays(1)){
            DateWindow single=new DateWindow(day,day);
            List<ViewEvent> rows=repository.findByViewedAtGreaterThanEqualAndViewedAtLessThan(single.start(),single.endExclusive());
            result.add(new DailyMetric(day,rows.size(),rows.stream().mapToLong(ViewEvent::getWatchSeconds).sum()));
        }
        return result;
    }

    public List<PlatformMetric> platforms(DateWindow window){
        List<PlatformMetric> result=new ArrayList<>();

        for(Platform platform : Platform.values()){
            long events = 0, audience = 0, seconds = 0;
            List<ViewEvent> rows=repository.findByViewedAtGreaterThanEqualAndViewedAtLessThanAndPlatform(
                    window.start(),window.endExclusive(),platform);
            events = rows.size();
            audience = rows.stream()
                    .map(ViewEvent::getViewerId)
                    .distinct()
                    .count();
            seconds = rows.stream().mapToLong(ViewEvent::getWatchSeconds).sum();
            result.add(new PlatformMetric(platform, events, audience, seconds));
        }
        return result;
    }
}

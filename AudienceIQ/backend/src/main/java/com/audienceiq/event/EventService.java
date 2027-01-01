package com.audienceiq.event;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class EventService {
    private static final Logger log = LoggerFactory.getLogger(EventService.class);
    private final EventRepository repository;
    public EventService(EventRepository repository){this.repository=repository;}

    @Transactional
    public EventResponse ingest(EventRequest r){
        var event=repository.save(new ViewEvent(r.sourceEventId(),r.viewerId(),r.contentTitle(),r.platform(),
                r.region(),r.viewedAt(),r.watchSeconds()));
        log.info("Accepted event sourceEventId={} platform={}",r.sourceEventId(),r.platform());
        return EventResponse.from(event);
    }

    @Transactional(readOnly=true)
    public Page<EventResponse> list(int page,int size){
        if(page<0 || size<1 || size>100) throw new IllegalArgumentException("page must be non-negative and size between 1 and 100");
        return repository.findAll(PageRequest.of(page,size,Sort.by(Sort.Direction.DESC,"viewedAt","id")))
                .map(EventResponse::from);
    }
}

package com.audienceiq.event;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/events")
public class EventController {
    private final EventService service;
    public EventController(EventService service){this.service=service;}
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public EventResponse create(@Valid @RequestBody EventRequest request){return service.ingest(request);}
    @GetMapping
    public Page<EventResponse> list(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size){
        return service.list(page,size);
    }
}

package dev.mbonigabay.event_mis.events;

import dev.mbonigabay.event_mis.events.api.EventDto;
import dev.mbonigabay.event_mis.events.internal.Event;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public ResponseEntity<EventDto> createEvent(@Valid @RequestBody EventDto eventDto) {
        Event newEvent = eventService.createEvent(eventDto.toEntity());
        return new ResponseEntity<>(toDto(newEvent), HttpStatus.CREATED);
    }

    @GetMapping
    public List<EventDto> getEvents() {
        return eventService.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventDto> getEventById(@PathVariable UUID id) {
        return eventService.findById(id)
                .map(event -> new ResponseEntity<>(toDto(event), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventDto> updateEvent(@PathVariable UUID id, @Valid @RequestBody EventDto eventDto) {
        return eventService.updateEvent(id, eventDto.toEntity())
                .map(updatedEvent -> new ResponseEntity<>(toDto(updatedEvent), HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable UUID id) {
        if (eventService.deleteEvent(id)) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    private EventDto toDto(Event event) {
        return new EventDto(event.getId(), event.getName(), event.getDescription(), event.getEventDate());
    }
}

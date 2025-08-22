package dev.mbonigabay.event_mis.events;

import dev.mbonigabay.event_mis.events.internal.Event;
import dev.mbonigabay.event_mis.events.internal.EventPublishedEvent;
import dev.mbonigabay.event_mis.events.internal.EventRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EventService {
    private final EventRepository eventRepository;
    private final ApplicationEventPublisher events;

    public EventService(EventRepository eventRepository, ApplicationEventPublisher events) {
        this.eventRepository = eventRepository;
        this.events = events;
    }

    /**
     * Creates a new event and publishes a corresponding application event.
     * The `events` publisher allows other modules to react to this action without
     * a direct dependency on the `attendees` or `notifications` modules.
     *
     * @param event The event entity to create.
     * @return The created event.
     */
    public Event createEvent(Event event) {
        Event newEvent = eventRepository.save(event);

        System.out.println("[events] New event created: " + newEvent.getName());

        // Publish an application event. Other modules will listen for this.
        this.events.publishEvent(new EventPublishedEvent(newEvent.getId(), newEvent.getName()));
        return newEvent;
    }

    /**
     * Retrieves all events.
     *
     * @return A list of all events.
     */
    public List<Event> findAll() {
        return eventRepository.findAll();
    }

    /**
     * Finds an event by its ID.
     *
     * @param id The ID of the event to find.
     * @return An Optional containing the event if found, otherwise empty.
     */
    public Optional<Event> findById(UUID id) {
        return eventRepository.findById(id);
    }

    /**
     * Updates an existing event.
     *
     * @param id The ID of the event to update.
     * @param updatedEvent The event data to update.
     * @return An Optional containing the updated event if it exists, otherwise empty.
     */
    public Optional<Event> updateEvent(UUID id, Event updatedEvent) {
        return eventRepository.findById(id).map(event -> {
            event.setName(updatedEvent.getName());
            event.setDescription(updatedEvent.getDescription());
            event.setEventDate(updatedEvent.getEventDate());
            return eventRepository.save(event);
        });
    }

    /**
     * Deletes an event by its ID.
     *
     * @param id The ID of the event to delete.
     * @return true if the event was deleted, false otherwise.
     */
    public boolean deleteEvent(UUID id) {
        if (eventRepository.existsById(id)) {
            eventRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
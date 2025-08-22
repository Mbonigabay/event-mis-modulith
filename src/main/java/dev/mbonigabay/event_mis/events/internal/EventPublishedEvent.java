package dev.mbonigabay.event_mis.events.internal;

import java.util.UUID;

public class EventPublishedEvent {
    private final UUID eventId;
    private final String eventName;

    public EventPublishedEvent(UUID eventId, String eventName) {
        this.eventId = eventId;
        this.eventName = eventName;
    }

    public UUID getEventId() {
        return eventId;
    }

    public String getEventName() {
        return eventName;
    }
}
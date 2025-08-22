package dev.mbonigabay.event_mis.attendee.internal;

import dev.mbonigabay.event_mis.attendee.AttendeeService;
import dev.mbonigabay.event_mis.events.internal.EventPublishedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
class AttendeeEventListener {
    private final AttendeeService attendeeService;

    public AttendeeEventListener(AttendeeService attendeeService) {
        this.attendeeService = attendeeService;
    }

    @EventListener
    @Transactional // The listener runs in its own transaction
    public void onEventPublished(EventPublishedEvent event) {
        System.out.println("[attendees] Received new event: " + event.getEventName());
        // Simulate registering a default attendee
        attendeeService.registerAttendeeForEvent(event.getEventId(), event.getEventName(), "Default Attendee");
    }
}
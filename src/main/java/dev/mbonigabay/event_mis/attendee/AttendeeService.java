package dev.mbonigabay.event_mis.attendee;

import dev.mbonigabay.event_mis.attendee.internal.Attendee;
import dev.mbonigabay.event_mis.attendee.internal.AttendeeRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AttendeeService {
    private final AttendeeRepository attendeeRepository;

    public AttendeeService(AttendeeRepository attendeeRepository) {
        this.attendeeRepository = attendeeRepository;
    }

    /**
     * Registers an attendee for a specific event.
     * This method is called by the `EventPublishedEventListener`
     * upon receiving the event publication.
     */
    public void registerAttendeeForEvent(UUID eventId, String eventName, String attendeeName) {
        Attendee attendee = new Attendee();
        attendee.setName(attendeeName);
        attendee.setEventId(eventId);
        attendeeRepository.save(attendee);
        System.out.println("[attendees] Registered attendee '" + attendeeName + "' for event: " + eventName);
    }
}
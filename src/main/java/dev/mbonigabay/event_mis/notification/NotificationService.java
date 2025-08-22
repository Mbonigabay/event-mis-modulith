package dev.mbonigabay.event_mis.notification;

import org.springframework.stereotype.Service;

import java.util.UUID;
@Service
public class NotificationService {

    /**
     * Simulates sending a notification for a new event.
     */
    public void sendNewEventNotification(UUID eventId, String eventName) {
        System.out.println("[notifications] Sending notification for new event: '" + eventName + "' (ID: " + eventId + ")");
        // In a real application, this would integrate with a messaging service or email provider.
    }
}
package dev.mbonigabay.event_mis.notification.internal;

import dev.mbonigabay.event_mis.events.internal.EventPublishedEvent;
import dev.mbonigabay.event_mis.notification.NotificationService;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
class NotificationEventListener {
    private final NotificationService notificationService;

    public NotificationEventListener(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @EventListener
    public void onEventPublished(EventPublishedEvent event) {
        System.out.println("[notifications] Received new event: " + event.getEventName());
        notificationService.sendNewEventNotification(event.getEventId(), event.getEventName());
    }
}
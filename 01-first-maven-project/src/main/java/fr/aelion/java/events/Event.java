package fr.aelion.java.events;

import java.time.Duration;
import java.time.ZonedDateTime;

/**
 * The main event class...
 */
public class Event {
    private final EventType type;
    private final ZonedDateTime start;
    private final Duration duration;

    public Event(EventType type, ZonedDateTime start) {
        this.type = type;
        this.start = start;
        this.duration = type.getDefaultDuration();
    }

    public EventType getType() {
        return type;
    }

    public ZonedDateTime getStart() {
        return start;
    }

    public Duration getDuration() {
        return duration;
    }

    public ZonedDateTime getEnd() {
        return start.plus(duration);
    }

    public boolean isDayOff() {
        // GET HTTP API data.gouv
        return true;
    }

    @Override
    public String toString() {
        return EventFormatter.formatEvent(this);
    }
}

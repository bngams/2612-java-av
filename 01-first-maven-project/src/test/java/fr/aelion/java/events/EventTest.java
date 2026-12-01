package fr.aelion.java.events;

import org.junit.jupiter.api.Test;

import java.time.ZonedDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EventTest {

    @Test
    void shouldReturnTheCorrectEventTypeLabel() {
        // assertions, assumptions...
        Event event = new Event(EventType.CLIENT_CALL, ZonedDateTime.now());
        assertEquals("Appel client", event.getType().getLabel());
    }
}

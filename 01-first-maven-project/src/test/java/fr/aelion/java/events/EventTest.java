package fr.aelion.java.events;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.ZonedDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EventTest {

    @BeforeEach
    void doSomethingBeforeEachTest() {

    }

    @Test
    void shouldReturnTheCorrectEventTypeLabel() {
        // assertions, assumptions...
        Event event = new Event(EventType.CLIENT_CALL, ZonedDateTime.now());
        assertEquals("Appel client", event.getType().getLabel());
    }
}

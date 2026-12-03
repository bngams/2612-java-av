package fr.aelion.java.events;

import org.junit.jupiter.api.Test;

import java.time.ZoneId;
import java.time.ZonedDateTime;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class EventFormatterTest {

    @Test
    void shouldFormatFullEvent() {
        Event event = new Event(
                EventType.CLIENT_CALL,
                ZonedDateTime.of(
                        2026,
                        12,
                        1,
                        16,
                        0,
                        0,
                        0,
                        ZoneId.of("Europe/Paris")
                )
        );

        String result = EventFormatter.formatEvent(event);

        assertTrue(result.startsWith("Appel client :"));
        // ...
    }
}

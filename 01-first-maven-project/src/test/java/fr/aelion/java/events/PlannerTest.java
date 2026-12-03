package fr.aelion.java.events;


import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.ZoneId;

import static org.mockito.Mockito.*;

class PlannerTest {

    @Test
    void shouldCallToStringOnEachEvent() {
        // Arrange
        Event e1 = Mockito.mock(Event.class);
        Event e2 = Mockito.mock(Event.class);

        when(e1.getDuration()).thenReturn(Duration.ofMinutes(70));
        when(e2.getDuration()).thenReturn(Duration.ofMinutes(30));

        when(e1.toString()).thenReturn("Mocked Event 1");
        when(e2.toString()).thenReturn("Mocked Event 2");

        when(e1.isDayOff()).thenReturn(true);
        when(e2.isDayOff()).thenReturn(false);

        // Act
        Planner.planEvents("TestUser", e1, e2);

        // Assert
        verify(e1, atLeastOnce()).getDuration();
        verify(e2, atLeastOnce()).getDuration();
    }

    @Test
    void savePlanShouldWorkLikeThis() {

    }
}


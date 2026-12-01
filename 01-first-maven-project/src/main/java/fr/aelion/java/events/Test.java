package fr.aelion.java.events;

import java.time.ZonedDateTime;

public class Test {

    public static void main() {
        // EventType.CLIENT_CALL => je ref un enum  object
        // ZonedDateTime.now() => new ZonedDateTime() ...
        Event event1 = new Event(EventType.CLIENT_CALL, ZonedDateTime.now());
        System.out.println(event1.getDuration());
        System.out.println(event1.getType().getLabel());
    }

}

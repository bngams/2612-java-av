import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

public class Main {

    static void main() {

        // load objects from ... DB, HTTP...

        //
        Event e1 = new Event("Event 1");
        Event e2 = new Event("Event 2");
        Event e3 = new Event("Event 3");
        Event e3Bis = new Event("Event 3");

        // Data structures

        // simple array
        Event[] eventsArray = {e2, e3};
        // eventsArray[1];

        // Collections
        // ArrayList
        List<Event> eventsList = new ArrayList<>();
        eventsList.add(e1);
        eventsList.add(e2);
        eventsList.add(e3);
        eventsList.add(e3Bis);
        System.out.println("List with duplicates : " + eventsList);

        // HashSet
        Set<Event> eventsSet = new HashSet<>();
        eventsSet.add(e1);
        eventsSet.add(e2);
        eventsSet.add(e3);
        eventsSet.add(e3Bis);
        System.out.println("Set without duplicates : " + eventsSet);

        // Iteration, ...
        for (int i = 0; i < eventsSet.size(); i++) {
            // ...
        }

        for (Event e : eventsSet) {
            // ...
        }

        // other iterations (while, do while, .iterator() ....)

        // lambas expressions
        eventsSet.forEach(event -> {
            System.out.println("forEach event" + event);
        });

        eventsSet.forEach(new Consumer<Event>() {
            @Override
            public void accept(Event event) {
                System.out.println("forEach event" + event);
            }
        });

        Consumer<Event> myObjectConsumer = new Consumer<Event>() {
            @Override
            public void accept(Event event) {
                System.out.println("forEach event" + event);
            }
        };

        Consumer<Event> myLambdaConsumer = (event) -> {
            System.out.println("forEach event" + event);
        };

        eventsSet.forEach(myLambdaConsumer);


        // streams
        eventsSet.stream()
            .map(Event::getTitle)
            .map(String::toUpperCase)
            .forEach(System.out::println);

        eventsSet.stream()
            .map(event -> {
                event.setTitle(event.getTitle().toUpperCase());
                return event;
            })
            .forEach(System.out::println);
    }
}

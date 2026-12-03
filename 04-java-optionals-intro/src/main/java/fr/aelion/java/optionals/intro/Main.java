package fr.aelion.java.optionals.intro;

import java.util.List;
import java.util.Optional;

public class Main {

    static void main() {
        List<Wizard> wizards = List.of(
            new Wizard("Gryfindor","phoenix feather core","Half Blood","Male","Harry Potter"),
            new Wizard("Gryfindor","unicorn hair core","Pure Blood","Male","Ronald Wisely"),
            new Wizard("Gryfindor","dragon heart string core","Mud Blood","Female","Hermione Granger"),
            new Wizard("Slytherin","unicorn hair core","Pure Blood","Male","Draco Malfoy"),
            new Wizard("Ravenclaw", "unicorn hair core", "Pure Blood", "Male", "Cedric Diggory")
        );

        Optional<Wizard> empty = Optional.empty();
        Optional<Wizard> wizard = Optional.of(wizards.get(0));
        Wizard wizard1 = (Wizard) Optional.ofNullable(null) // get from db, load from file
                .orElse(wizards.getFirst());
        System.out.println(wizard1.getName());
    }
}

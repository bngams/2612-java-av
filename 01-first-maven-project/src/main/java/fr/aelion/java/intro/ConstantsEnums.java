package fr.aelion.java.intro;

// TODO: specific file if used by other application parts...
enum Level {
    LOW,
    MEDIUM,
    HIGH
}

public class ConstantsEnums {

    // constant value static + final
    private static final String MY_VAR = "some value";

    static void main() {
        System.out.println(MY_VAR);
        Level myLevel = Level.LOW;
        System.out.println(myLevel);
    }
}

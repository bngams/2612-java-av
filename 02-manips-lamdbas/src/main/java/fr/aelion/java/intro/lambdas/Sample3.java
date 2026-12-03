package fr.aelion.java.intro.lambdas;

import java.util.function.BiFunction;

public class Sample3 {
    static void main() {
        StringConcat myLambda = (s1, s2) -> s1 + " " + s2;

        System.out.println(myLambda.concat("Hello", "Lambdas"));

        BiFunction<String, String, String> myLambdaConcat = (s1, s2) -> s1 + " " + s2;

        System.out.println(myLambdaConcat.apply("Hello", "Lambdas"));
    }
}

package fr.aelion.java.intro.lambdas;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Sample2 {

    static void main() {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9);

        // Créer une lambda pour vérifier si un nombre est pair
        Predicate<Integer> isEven = (n) -> {
            return (n % 2 == 0);
        };

        Predicate<Integer> isEvenShort = n -> n % 2 == 0;

        // Utiliser votre lambda pour déterminer et afficher les nombres pairs
        numbers.forEach(n -> {
            if(isEven.test(n)) {
                System.out.println(n);
            }
        });

        // utiliser des mecanismes de filtre sur les collections => streams
        numbers.stream().filter(isEven).forEach(System.out::println);

        // /!\ syntaxe plus courte mais perf. selon volume ???
        // si pas bcp de volume, complexite...
        // => je mets en avant une syntaxe simple
        // si bcp de volume, complexite...
        // => pe que les streams permettent d'optimiser...

    }
}

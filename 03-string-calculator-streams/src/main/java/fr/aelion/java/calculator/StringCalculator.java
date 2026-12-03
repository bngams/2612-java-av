package fr.aelion.java.calculator;


import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StringCalculator {

    public static int add(String numbers) {
        if (numbers.isBlank()) {
            return 0;
        }

        String delimiterRegex = ",|\\R";
        if (numbers.startsWith("//")) {
            int headerEnd = numbers.indexOf('\n');
            String header = numbers.substring(2, headerEnd);
            numbers = numbers.substring(headerEnd + 1);

            List<String> custom = Pattern.compile("\\[(.+?)]").matcher(header)
                    .results()
                    .map(r -> r.group(1))
                    .sorted(Comparator.comparingInt(String::length).reversed()) // "**" avant "*"
                    .map(Pattern::quote)
                    .toList();
            if (custom.isEmpty()) {                 // //;\n1;2
                custom = List.of(Pattern.quote(header));
            }
            delimiterRegex += "|" + String.join("|", custom);
        }


        Consumer<Integer> NegativeNumberException = (n) -> {
            if(n < 0) {
                throw new IllegalArgumentException("Negatives are not allowed: " + n);
            }
        };

        // splitAsStream "1 , 2,3,X" => Integer.parseInt("X");
        List<Integer> values = Pattern.compile(delimiterRegex)
                .splitAsStream(numbers)
                .map(String::trim) // "1 " => "1"
                .map(Integer::parseInt) // "1" => 1
                // another exception we can treat
                // .peek(NegativeNumberException)
                .toList();

        String negatives = values.stream()
                .filter(n -> n < 0)
                .map(String::valueOf)
                .collect(Collectors.joining(", "));
        if (!negatives.isEmpty()) {
            throw new IllegalArgumentException("Negatives are not allowed: " + negatives);
        }

        return values.stream()
                .filter(n -> n <= 1000)
                .mapToInt(Integer::intValue)
                .sum();
    }


    // bad prompting with 100% stream
    public static int addFullStream(String numbers) {
        // simplified class
        record Input(String header, String body) {}

        return Stream.of(numbers)
                .filter(s -> !s.isBlank())                       // blank -> flux vide -> somme 0
                // 1. séparer l'en-tête "//...\n" du corps
                .map(s -> s.startsWith("//")
                        ? new Input(s.substring(2, s.indexOf('\n')), s.substring(s.indexOf('\n') + 1))
                        : new Input("", s))
                // 2. construire la regex de délimiteurs puis découper le corps
                .flatMap(in -> {
                    String regex = Stream.concat(
                                    Stream.of(",", "\\R"),
                                    Stream.of(in.header())
                                            .filter(h -> !h.isEmpty())
                                            .flatMap(h -> {
                                                List<String> bracketed = Pattern.compile("\\[(.+?)]")
                                                        .matcher(h).results()
                                                        .map(r -> r.group(1))
                                                        .toList();
                                                return bracketed.isEmpty() ? Stream.of(h) : bracketed.stream();
                                            })
                                            .sorted(Comparator.comparingInt(String::length).reversed())
                                            .map(Pattern::quote))
                            .collect(Collectors.joining("|"));
                    return Pattern.compile(regex).splitAsStream(in.body());
                })
                // 3. parsing
                .map(String::trim)// "1 ," => "1"
                .map(Integer::parseInt)
                // 4. négatifs + somme en une passe, exception dans le finisher
                .collect(Collectors.teeing(
                        Collectors.filtering(n -> n < 0,
                                Collectors.mapping(String::valueOf, Collectors.joining(", "))),
                        Collectors.filtering(n -> n >= 0 && n <= 1000,
                                Collectors.summingInt(Integer::intValue)),
                        (negatives, sum) -> {
                            if (!negatives.isEmpty()) {
                                throw new IllegalArgumentException("Negatives are not allowed: " + negatives);
                            }
                            return sum;
                        }));
    }
}

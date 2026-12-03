package fr.hiit.javatraining.streams;

import java.util.List;

public class Sum {

    private Sum() {
    }

    public static int calculate7(List<Integer> numbers) {
        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        return total;
    }

    public static int calculate(List<Integer> people) {
        return people.stream() // Convert collection to Stream
                // reduce(startValue, function)
                // reduce(startValue, (currentValue, valueFromStream) -> currentValue +  valueFromStream)
                .reduce(0, (total, number) -> total + number); // Sum elements with 0 as starting value
                // .mapToInt(Integer::intValue) // IntStream
                // .sum();
    }

}

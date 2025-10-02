package todocode;

import java.util.*;
import java.util.stream.*;

public class StreamPureFunctions {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        // map: pure function -> doubles each element
        List<Integer> doubled = numbers.stream()
                .map(n -> n * 2) // pure function
                .collect(Collectors.toList());

        // filter: pure function -> keeps even numbers
        List<Integer> evens = numbers.stream()
                .filter(n -> n % 2 == 0) // pure function
                .collect(Collectors.toList());

        // reduce: pure function -> sum of all elements
        int sum = numbers.stream()
                .reduce(0, (a, b) -> a + b); // pure function

        System.out.println("Doubled: " + doubled);
        System.out.println("Evens: " + evens);
        System.out.println("Sum: " + sum);
    }
}

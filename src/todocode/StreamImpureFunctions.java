package todocode;

import java.util.*;
import java.util.stream.*;

public class StreamImpureFunctions {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> results = new ArrayList<>();

        // Impure: modifies external list (side effect!)
        numbers.stream()
                .map(n -> {
                    results.add(n * 2); // mutating external state
                    return n;
                })
                .forEach(System.out::println);

        System.out.println("Results (modified externally): " + results);
    }
}

package streams;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountOccurrences {
    public static void main(String[] args) {
        List<String> items = List.of("apple", "banana", "apple", "orange", "banana", "apple");

        Map<String, Long> countOccurrences = items.stream()
                .collect(Collectors.groupingBy(
                        item -> item,
                        Collectors.counting()
                ));

        System.out.println(countOccurrences);

        Map<String, Long> mapOccurrences = items.stream()
                .collect(Collectors.groupingBy(
                    Function.identity(),
                    Collectors.counting()));

        System.out.println(mapOccurrences);
    }
}

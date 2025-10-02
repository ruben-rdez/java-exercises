package todocode;

import java.util.List;
import java.util.function.Predicate;

public class PredicateNotExample {
    public static void main(String[] args) {
        List<String> names = List.of("Alice", "", "Bob", "  ", "Charlie");

        Predicate<String> isBlank = String::isBlank;

        List<String> nonBlankNames = names.stream()
                .filter(Predicate.not(isBlank))
                .toList();

        System.out.println(nonBlankNames);
    }
}

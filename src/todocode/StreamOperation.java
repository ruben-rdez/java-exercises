package todocode;

import java.util.Arrays;
import java.util.List;

public class StreamOperation {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Suki", "Tutsis", "Lokis", "Narita");

        System.out.println("Stateless Operation");
        names.stream()
                .filter(name -> name.startsWith("N"))
                .forEach(System.out::println);

        System.out.println("Stateful Operation");
        names.stream()
                .distinct()
                .forEach(System.out::println);

        System.out.println("Stateful Operation");
        names.stream()
                .sorted()
                .forEach(System.out::println);
    }
}

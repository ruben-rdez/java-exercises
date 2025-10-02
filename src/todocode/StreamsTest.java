package todocode;

import java.util.List;

public class StreamsTest {

    private static List<String> newList() {
        return List.of("Argentina", "Brasil", "Chile", "Colombia", "Ecuador", "Peru", "Uruguay");
    }

    public static void main(String[] args) {
        List<String> countries = newList();

        countries.stream()
                .filter(country -> country.length() >= 6)
                .map(String::toUpperCase)
                .sorted()
                .forEach(System.out::println);
    }
}

package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CharCounter {
    public static void main(String[] args) {
        List<String> countries = Arrays.asList("Germany", "France", "Brussels", "Denmark", "Poland");
        char searchChar = 's';

        Map<String, Integer> mapCharCounter = charCounter(countries, searchChar);
        mapCharCounter.forEach((country, count) ->
                        System.out.println(country + " -> " + count)
                );
    }

    private static Map<String, Integer> charCounter(List<String> countries, char searchChar) {
        return countries.stream()
                .collect(Collectors.toMap(
                    country -> country,
                    country -> (int) country.toLowerCase()
                            .chars()
                            .filter(c -> c == Character.toLowerCase(searchChar))
                            .count()
                ));
    }
}

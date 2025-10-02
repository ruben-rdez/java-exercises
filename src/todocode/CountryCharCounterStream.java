package todocode;

import java.util.Arrays;
import java.util.*;
import java.util.stream.Collectors;

public class CountryCharCounterStream {
    public static void main(String[] args) {
        List<String> countries = Arrays.asList("Mexico", "Canada", "Argentina", "Brazil", "Peru");
        char searchChar = 'a';

        Map<String, Integer> ocurrences = countCharInCountries(countries, searchChar);

        ocurrences.forEach((country, count) ->
                System.out.println(country + " -> " + count));
    }

    private static Map<String, Integer> countCharInCountries(List<String> countries, char searchChar) {

        return countries.stream()
                .collect(Collectors.toMap(
                        country -> country,
                        country -> (int) country.toLowerCase()
                                                       .chars()
                                                       .filter(c -> c == Character.toLowerCase(searchChar))
                                                       .count()
                ));
    }

    public static Map<String, Integer> countCharInListCountries(List<String> countries, char ch) {
        Map<String, Integer> result = new HashMap<>();

        for (String country : countries) {
            int count = 0;
            for (char c : country.toCharArray()) {
                if (Character.toLowerCase(c) == Character.toLowerCase(ch)) {
                    count++;
                }
            }
            result.put(country, count);
        }

        return result;
    }

}

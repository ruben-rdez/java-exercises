package streams;

import java.util.Arrays;
import java.util.List;

public class FirstNonEmptyString {
    public static void main(String[] args) {
        List<String> strings = Arrays.asList("","", "Hello", "Suki", "");

        String firstNonEmpty = strings.stream()
                .filter(s -> !s.isEmpty())
                .findFirst()
                .orElse(null);

        System.out.println(firstNonEmpty);
    }
}

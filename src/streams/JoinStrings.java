package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JoinStrings {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("apple", "Banana", "Avocado", "Mango", "Apricot");

        String joinFruits = fruits.stream()
                .collect(Collectors.joining(",", "[", "]"));

        System.out.println(joinFruits);
    }
}

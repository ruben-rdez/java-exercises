package streams;

import java.util.Arrays;
import java.util.List;

public class CountStartingWithA {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("apple", "Banana", "Avocado", "Mango", "Apricot");

        long countWithA = fruits.stream()
                .filter(f -> f.toUpperCase().startsWith("A"))
                .count();

        System.out.println(countWithA);
    }
}

package streams;

import java.util.Arrays;
import java.util.List;

public class SumOfElements {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5);

        Integer sumOfElements = numbers.stream()
                .reduce(0, Integer::sum);

        System.out.println("Sum of elements: " + sumOfElements);

        Integer productOfElements = numbers.stream()
                .reduce(1, (a, b) -> (a * b));

        System.out.println("Product of elements: " + productOfElements);

        int sumElements = numbers.stream()
                .mapToInt(Integer::intValue)
                .sum();

        System.out.println(sumElements);
    }
}

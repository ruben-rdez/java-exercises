package streams;

import java.util.Arrays;
import java.util.List;

public class SquareNumbers {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5);

        List<Integer> squareNumbers = numbers.stream()
                .map(n -> (n * n))
                .toList();

        System.out.println(squareNumbers);

    }
}

package streams;

import java.util.Arrays;
import java.util.List;

public class SumEvenNumbers {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6);

        Integer sumEven = numbers.stream()
                .filter(n -> (n % 2 == 0))
                .reduce(0, Integer::sum);

        System.out.println("Sum of even numbers: " + sumEven);
    }
}

package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class MaxNumber {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5,10,2,8,20);

        Optional<Integer> maxNumber = numbers.stream()
                .max(Comparator.naturalOrder());

        System.out.println(maxNumber.get());

        Integer maximumNumber = numbers.stream().min(Comparator.reverseOrder())
                .orElse(null);

        System.out.println(maximumNumber);

        Integer maxN = numbers.stream()
                .reduce(0, Integer::max);

        System.out.println(maxN);

    }
}

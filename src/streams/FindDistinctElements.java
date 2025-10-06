package streams;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FindDistinctElements {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5,2,8,2,3,5,9,3);

        List<Integer> distinctElements = numbers.stream()
                .distinct()
                .toList();

        System.out.println(distinctElements);

        Set<Integer> setDistinctElements = new HashSet<>(numbers);
        System.out.println(setDistinctElements);

        Set<Integer> setElements = numbers.stream()
                .collect(Collectors.toSet());
        System.out.println(setElements);
    }
}

package todocode;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MajorityElement {
    public static void main(String[] args) {
        int[] arr =  {2, 2, 1, 1, 2, 2, 3, 2};
        int number = arr.length;

        Optional<Integer> majority = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > number/2)
                .map(Map.Entry::getKey)
                .findFirst();

        System.out.println("Majority Elements: " + majority.orElse(null));
    }
}

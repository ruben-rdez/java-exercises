package todocode;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MissingElements {
    public static void main(String[] args) {
        int[] array = {2,3,3,3,4,4,5,7,8,9,1};

        Set<Integer> missingSet = Arrays.stream(array)
                .boxed()
                .collect(Collectors.toSet());

        List<Integer> missingList = IntStream.rangeClosed(1, 9)
                .filter(num -> !missingSet.contains(num))
                .boxed()
                .toList();

        System.out.println(missingList);
    }
}

package todocode;

import java.util.Arrays;

public class SecondSmallestNumber {
    public static void main(String[] args) {
        int[] numbers = {10,5,8,20,5,3,18};

        Integer secondSmallest = Arrays.stream(numbers)
                .boxed()
                .distinct()
                .sorted()
                .skip(1)
                .findFirst()
                .orElse(null);

        System.out.println("Second Smallest Number: " + secondSmallest);
    }
}

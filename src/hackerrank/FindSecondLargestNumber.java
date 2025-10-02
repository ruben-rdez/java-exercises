package hackerrank;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FindSecondLargestNumber {
    public static void main(String[] args) {
        int[] numbers = {1, 5, 3, 7, 7, 2};
        System.out.println("Second largest number: " + findSecondLargest(numbers));
        System.out.println("Second largest number: " + findSecondLargestV2(numbers));
    }

    private static int findSecondLargest(int[] numbers) {
        Arrays.sort(numbers);
        int largest = numbers[numbers.length - 1];
        for (int i = numbers.length - 2; i >= 0; i--) {
            if (numbers[i] < largest) {
                return numbers[i];
            }
        }
        return -1; // Return -1 if there is no second largest number
    }

    private static int findSecondLargestV2(int[] numbers) {
        Integer num = Arrays.stream(numbers)
                .boxed()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(-1);

        return num;
    }
}

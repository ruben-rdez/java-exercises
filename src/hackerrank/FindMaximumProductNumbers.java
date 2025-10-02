package hackerrank;

import java.util.Arrays;

public class FindMaximumProductNumbers {
    public static void main(String[] args) {
        Integer [] numbers = {-10, -10, 5, 2};
        System.out.println("Maximum product of three numbers: " + findMaxProduct(numbers));
    }

    public static int findMaxProduct(Integer[] numbers) {
        int n = numbers.length;
        if (n < 3) {
            throw new IllegalArgumentException("At least three numbers are required.");
        }

        Arrays.sort(numbers);

        return Math.max(numbers[n - 1] * numbers[n - 2] * numbers[n - 3],
                        numbers[0] * numbers[1] * numbers[n - 1]);
    }
}

package hackerrank;

import java.util.Arrays;

public class SmallestMissingPositive {
    public static void main(String[] args) {
       //int[] numbers = {1, 3, 6, 4, 1, 2};
         int[] numbers = {1, 2, 3, 5};
         System.out.println("Smallest missing positive integer: "
                 + findSmallestMissingPositive(numbers));
    }

    public static int findSmallestMissingPositive(int[] numbers) {
        Arrays.sort(numbers);
        int smallestMissing = 1;

        for (int num : numbers) {
            if (num == smallestMissing) {
                smallestMissing++;
            }
        }
        return smallestMissing;
    }
}

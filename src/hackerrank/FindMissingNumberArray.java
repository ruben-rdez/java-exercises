package hackerrank;

public class FindMissingNumberArray {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 5};
        System.out.println("Missing number: " + findMissingNumber(numbers));
    }

    public static int findMissingNumber(int[] numbers) {
        int n = numbers.length + 1;
        int totalSum = n * (n + 1) / 2; // Sum of first n natural numbers
        int arraySum = 0;

        for (int num : numbers) {
            arraySum += num;
        }

        return totalSum - arraySum; // The missing number
    }
}

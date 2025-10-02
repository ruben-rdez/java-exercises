import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PairSumFinder {
    public static List<String> findPairs(int[] arr, int targetSum) {
        List<String> pairs = new ArrayList<>();
        Set<Integer> seenNumbers = new HashSet<>();

        for (int number : arr) {
            int complement = targetSum - number;
            if (seenNumbers.contains(complement)) {
                pairs.add("(" + complement + ", " + number + ")");
            }
            seenNumbers.add(number);
        }

        return pairs;
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 3, 5, 6, 4, 7, 8, 9};
        int targetSum = 7;

        List<String> pairs = findPairs(arr, targetSum);

        System.out.println("Pairs with sum " + targetSum + ": " + String.join(" , ", pairs));
    }
}

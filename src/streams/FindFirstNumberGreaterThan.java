package streams;

import java.util.Arrays;
import java.util.List;

public class FindFirstNumberGreaterThan {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(3,7,12,5,20);

        Integer firstGreaterThan = numbers.stream()
                .sorted() // 3, 5, 7, 12, 20
                .filter(n -> (n > 10))// 12, 20
                .findFirst()
                .orElse(null);

        System.out.println(firstGreaterThan);
    }
}

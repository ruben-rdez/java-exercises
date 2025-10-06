package streams;

import java.util.Arrays;
import java.util.List;

public class AllPositive {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5,10,3,8,2,-9);

        boolean allPositive = numbers.stream()
                .allMatch(n -> (n > 0));

        System.out.println(allPositive);
    }
}

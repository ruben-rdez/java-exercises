package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortLists {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5,1,1,5,8,3,2,10);

        List<Integer> lstAscending = numbers.stream()
                .distinct()
                .sorted()
                .toList();

        System.out.println(lstAscending);

        List<Integer> lstDescending = numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .toList();

        System.out.println(lstDescending);
    }
}

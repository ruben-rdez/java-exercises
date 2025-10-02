package todocode;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CommonElements {
    public static void main(String[] args) {
        Integer[] arr1 = {1, 2, 3, 4, 5, 6};
        Integer[] arr2 = {4, 5, 6, 7, 8};

        List<Integer> commonElements = Arrays.stream(arr1)
                .filter(number-> Arrays.asList(arr2).contains(number))
                .toList();

        System.out.println("Common Elements: "+ commonElements);
    }
}

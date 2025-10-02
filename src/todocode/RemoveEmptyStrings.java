package todocode;

import java.util.Arrays;
import java.util.Objects;

public class RemoveEmptyStrings {
    public static void main(String[] args) {
        String[] input = {"Hello", "", " ", "World", "", "Java", "", null};

        String[] filtered = Arrays.stream(input)
                .filter(Objects::nonNull)
                .filter(s -> !s.isBlank())
                .toArray(String[]::new);

        System.out.println(Arrays.toString(filtered));
    }
}

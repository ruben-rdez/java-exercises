package todocode;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ExampleColle {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(29, 34, 82, 76, 54, 12, 3);

        //Find the max value
        Optional<Integer> maxValue = numbers.stream().max(Comparator.naturalOrder());

        //Find the min value
        Optional<Integer> minValue = numbers.stream().min(Comparator.naturalOrder());

        if(maxValue.isPresent() && minValue.isPresent()){
            System.out.println("Maximum value: " + maxValue.get());
            System.out.println("Minimum value: " + minValue.get());
        } else {
            System.out.println("List is empty");
        }
    }
}

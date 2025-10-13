package streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitionEvenOdd {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(5, 10, 15, 20, 25, 30, 35, 40);

        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> (n % 2 == 0))
                .toList();

        List<Integer> oddNumbers = numbers.stream()
                .filter(n -> (n % 2 != 0))
                .toList();

        System.out.println("Even Numbers: " + evenNumbers);
        System.out.println("Odd Numbers: " + oddNumbers);

        Map<Boolean, List<Integer>> PartitionMap = numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));

        System.out.println("Partition Map: " + PartitionMap);
    }
}

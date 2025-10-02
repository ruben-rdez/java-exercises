import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ArraysTest {
    public static void main(String[] args){
        Integer[] array = {1,2,3,4,5};
        int[] arrays = {6,7,8,9,0};

        List<Integer> nums = Arrays.asList(array);
        List<Integer> numbers = IntStream.of(arrays).boxed().toList();
        List<Integer> merged = Stream.concat(nums.stream(), numbers.stream())
                .sorted(Comparator.reverseOrder()).toList();
        System.out.println(merged);

        Integer[] numeritos = nums.toArray(new Integer[0]);
        int[] numis = numbers.stream().mapToInt(Integer::intValue).toArray();
        System.out.println(Arrays.toString(numis));

        Integer maxi = IntStream.of(arrays).max().getAsInt();
        System.out.println(maxi);

        double avg = numbers.stream().mapToDouble(Integer::doubleValue).average().getAsDouble();
        System.out.println(avg);

        List<Integer> numss = Arrays.asList(12, 13, 18, 21, 90, 11);
        List<Integer> lstStartingWith = numss.stream()
                .filter(n->String.valueOf(n).startsWith("1"))
                .toList();

        int[] arr = {2,4,2,3,1,5, 5,78,3,1,5};
        Arrays.stream(arr).boxed().collect(Collectors.groupingBy(a->a, Collectors.counting()))
                .entrySet().stream()
                .filter(entry ->entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .forEach(System.out::println);

        List<Integer> numbers1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Map<Boolean, List<Integer>> partitionedNumbers = numbers1.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println(partitionedNumbers);

        Double avgSalary = EmployeeDatabase.getAllEmployees().stream()
                .filter(e -> e.getDept().equalsIgnoreCase("A"))
                .map(e -> e.getSalary())
                .mapToDouble(i -> i)
                .average()
                .getAsDouble();
    }
}

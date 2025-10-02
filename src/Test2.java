import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Test2 {
    public static void main(String[] args){
        int[] array1 = {1, 3, 5, 6, 7, 201};
        int[] array2 = {3, 5, 6, 99};
        Integer[] array3 = {10, 11, 12, 13, 18, 19};

        IntStream sorted = IntStream.concat(Arrays.stream(array1), Arrays.stream(array2)).distinct().sorted();
        List<Integer> integerList = IntStream.concat(Arrays.stream(array1), Arrays.stream(array2))
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println(Arrays.toString(sorted.toArray()));
        System.out.println(integerList);

        List<Integer> integerList2 = Arrays.stream(array3).toList();
        List<Integer> integerList1 = Arrays.stream(array1).boxed().toList();
        Integer[] array = integerList.toArray(new Integer[0]);
        int[] numbers = integerList.stream().mapToInt(Integer::intValue).toArray();

        List<String> names = Arrays.asList("John", "Peter", "Susan", "Kim", "Jen",
                "George", "Alan", "Stacy", "Michelle", "john");

        List<String> namesWithM = names.stream().filter(name -> name.startsWith("M")).toList();
        System.out.println(namesWithM);

        //Map Transformation: Converting strings to uppercase
        List<String> listUpper = names.stream().map(String::toUpperCase).toList();
        System.out.println(listUpper);

        //Filtering: Finding strings that start with a specific letter
        List<String> namesWithS = names.stream().filter(name -> name.startsWith("S")).toList();
        System.out.println(namesWithS);

        //Sorting: Arranging strings by length
        List<String> listSorted = names.stream().sorted(Comparator.comparing(String::length)).toList();
        System.out.println(listSorted);

        //Finding Maximum: Identifying the longest string
        String strLongest = names.stream().max(Comparator.comparing(String::length)).get();
        System.out.println(strLongest);

        names.stream()
                .max(Comparator.comparing(String::length))
                .ifPresent(s -> System.out.println(s + " (" + s.length() + ")"));

        //Counting: Counting strings that meet a condition
        long count = names.stream().filter(name -> name.startsWith("J")).count();
        System.out.println(count);

        long count1 = names.stream().filter(name -> name.length() > 4).count();
        System.out.println(count1);

        //Limiting & Joining: Taking first n elements and joining them
        String strJoined = names.stream().limit(4).collect(Collectors.joining(", "));
        System.out.println(strJoined);

        //Grouping: Organizing strings by their first letter
        Map<Character, List<String>> collected = names.stream()
                .collect(Collectors.groupingBy(name -> name.charAt(0)));
        System.out.println(collected);

        //Duplicate Removal: Eliminating case-insensitive duplicates
        List<String> distinct = names.stream().distinct().toList();
        System.out.println(distinct);

        List<String> list = names.stream().map(String::toLowerCase).distinct().toList();
        System.out.println(list);

        List<String> values = names.stream().collect(
                        Collectors.toMap(
                                String::toLowerCase,
                                Function.identity(),
                                (existing, replacement) -> existing
                        ))
                .values().stream().toList();
        System.out.println(values);

        //Frequency Mapping: Counting occurrences of string lengths
        Map<Integer, Long> collect = names.stream().collect(Collectors.groupingBy(String::length,
                Collectors.counting()));
        System.out.println(collect);

        //Flat Mapping: Breaking strings into characters and counting unique ones
        long count2 = names.stream().map(String::toLowerCase)
                .flatMapToInt(CharSequence::chars)
                .distinct()
                .count();
        System.out.println(count2);

        //Partitioning: Dividing strings into two groups based on length
        Map<Boolean, List<String>> partitioned = names.stream()
                .collect(Collectors.partitioningBy(name -> name.length() > 5));
        System.out.println("Longer than 5 chars: " + partitioned.get(true));
        System.out.println("5 chars or fewer: " + partitioned.get(false));

        //Filtering & Transformation: Finding strings with specific characters
        Stream<String> e = names.stream().filter(name -> name.toLowerCase().contains("e"))
                .map(name -> name + " contains 'e'");
        e.forEach(System.out::println);

        //Matching Operations: Checking if any string meets a criterion
        boolean anyMatch = names.stream().anyMatch(name -> name.length() == 5);
        System.out.println(anyMatch);

        //Advanced Grouping: Organizing strings by length
        Map<Integer, List<String>> collect1 = names.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(collect1);

        //Statistics: Generating summary statistics for string lengths
        IntSummaryStatistics stats = names.stream().mapToInt(String::length).summaryStatistics();
        System.out.println("Min length: " + stats.getMin());
        System.out.println("Max length: " + stats.getMax());
        System.out.println("Average length: " + stats.getAverage());
        System.out.println("Total count: " + stats.getCount());
    }
}

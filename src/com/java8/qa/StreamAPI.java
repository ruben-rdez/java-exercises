package com.java8.qa;

import java.util.Map;
import java.util.stream.Stream;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamAPI {
    public static void main(String[] args){
        Stream<Double> streams = Stream.generate(Math::random).limit(8);
        System.out.println(streams.toList());

        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Alice");
        List<String> result = names.stream()
                .filter(name -> name.startsWith("A"))// Intermediate: Filter names starting with 'A'
                .map(String::toUpperCase) // Intermediate: Convert to uppercase
                .sorted() // Intermediate: Sort names
                .distinct() // Intermediate: Remove duplicates
                .toList(); // Terminal: Collect to List
        System.out.println(result);

        Map<Character, List<String>> collect = names.stream()
                .collect(Collectors.groupingBy(name -> name.charAt(0)));
        System.out.println(collect);

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
        Map<Boolean, List<Integer>> partitioned = numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println(partitioned);

        List<Integer> numbs = List.of(1,2,3,4,5,6,7,8,9,0);
        int sum = numbs.stream().collect(Collectors.summingInt(Integer::intValue));
        int sumi = numbs.stream().mapToInt(Integer::intValue).sum();
        int sumis = numbs.stream().reduce(Integer::sum).get();
        double average = numbs.stream().collect(Collectors.averagingDouble(Integer::doubleValue));
        System.out.println(sum);
        System.out.println(average);
    }
}

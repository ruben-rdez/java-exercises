import java.util.Arrays;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamsAllCodeSolutions {
    public static void main(String[] args){
        List<Integer> nums = Arrays.asList(1,2,3,4,5,6,7,8,9,108,4,7);
        int[] arr = {1,2,3,4};

        // Write a program to find the sum of all elements in a List using streams.
        int sums = nums.stream().mapToInt(Integer::intValue).sum();
        Integer suma = IntStream.of(arr).sum();
        System.out.println("Sum of all numbers: " + sums);

        //Given a List of integers, write a program to find the maximum element using streams.
        int max= nums.stream().max(Comparator.naturalOrder()).get();
        Integer maxi = IntStream.of(arr).max().getAsInt();
        System.out.println("Max element: " + max);

        //Given a List of strings, write a program to count the number of strings that start
        // with a specific character using streams.
        List<String> fruits = Arrays.asList("apple", "banana", "cherry", "coconut", "grape");
        long total = fruits.stream().filter(f -> f.startsWith("a")).count();
        System.out.println(total);

        //Write a program to convert a List of strings to uppercase using streams.
        List<String> lstUpper = fruits.stream().map(String::toUpperCase).toList();
        lstUpper.forEach(System.out::println);
        //fruits.stream().map(String::toUpperCase).forEach(System.out::println);

        //Given a List of integers, write a program to filter out the even numbers using streams.
        // Count the number of elements in a list that satisfy a specific condition using streams.
        nums.stream().filter(n -> n % 2 == 0).forEach(System.out::println);
        long count = nums.stream().filter(n -> n % 2 == 0).count();
        System.out.println(count);

        //Write a program to find the average of a List of floating-point numbers using streams.
        List<Double> numsFloat = Arrays.asList(1.3, 2.4, 3.1, 4.2, 5.4);
        double avg = numsFloat.stream().mapToDouble(Double::doubleValue).average().getAsDouble();
        System.out.println("avg ::"+avg);

        //Given a List of strings, write a program to concatenate all the strings using streams.
        String collectJoin = fruits.stream().collect(Collectors.joining(","));
        System.out.println(collectJoin);

        //Write a program to remove duplicate elements from a List using streams.
        nums.stream().distinct().forEach(System.out::println);

        //Given a List of objects, write a program to sort the objects based on a specific attribute using streams.
        List<Person> people = Arrays.asList(
                new Person("Alice", 21),
                new Person("Anna", 29),
                new Person("Bob", 30),
                new Person("Barbie", 56),
                new Person("Charlie", 20)
        );
        Collections.sort(people, Comparator.comparing(Person::getName));
        System.out.println(people);
        people.stream().sorted(Comparator.comparing(Person::getName).reversed()).forEach(System.out::println);

        //Write a program to check if all elements in a List satisfy a given condition using streams.
        List<Integer> numbers = Arrays.asList(2, 4, 6, 8, 10);
        boolean allEven = numbers.stream().allMatch(n -> n % 2 == 0);
        System.out.println("All numbers are even: " + allEven);

        //Sort a list of strings in ascending order using streams.
        fruits.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

        //Check if a list contains a specific element using streams.
        boolean anyMatch = fruits.stream().anyMatch(f -> f.equals("grape"));
        System.out.println(anyMatch);

        //Create a new list containing the square of each element from the original list using streams
        nums.stream().map(n -> n*n).toList().forEach(System.out::println);

        //Find the average length of strings in a list using streams.
        fruits.stream().mapToInt(String::length).average();

        //Find the longest string in a list using streams.
        fruits.stream().mapToInt(String::length).max();

        //Remove null values from a list using streams.
        List<String> nonNullValues = fruits.stream()
                .filter(Objects::nonNull)
                .toList();

        //Find the second smallest element in a list of integers using streams.
        Optional<Integer> secondSmallest = numbers.stream()
                .distinct()
                .sorted()
                .skip(1)
                .findFirst();

        //Find the intersection of two lists using streams
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> list2 = Arrays.asList(4, 5, 6, 7, 8);

        List<Integer> intersection = list1.stream()
                .filter(list2::contains)
                .toList();

    }
}

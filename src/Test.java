import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Test {
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(11,19,7,22,97,56,43,88,19,7);
        int[] array = {6,9,0,2,1,5,7,6,0,21};

        List<String> pets = Arrays.asList("Suki","Tutsi","Lokis","Suncho","Narita","Suki");
        String[] fruits = {"apple","orange","grape","banana","orange","watermelon"};
        String[] names = {"Suki","Tutsi","Lokis","Suncho","Narita","Suki"};

        numbers.stream().sorted().forEach(System.out::println);
        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println(numbers);

        numbers.stream().filter(n->n % 2 != 0).forEach(System.out::println);
        numbers.stream().distinct().forEach(System.out::println);

        List<Integer> list1 = Arrays.stream(array).boxed().distinct().sorted(Comparator.reverseOrder()).toList();
        List<String> list2 = Arrays.stream(fruits).toList();
        System.out.println(list1);

        Integer[] array2 = numbers.toArray(new Integer[0]);
        int[] array3 = numbers.stream().mapToInt(Integer::intValue).toArray();
        int[] array5 = numbers.stream().mapToInt(i->i).toArray();
        String[] array4 = pets.toArray(new String[0]);

        String[] merged = Stream.concat(Stream.of(fruits), Stream.of(names)).toArray(String[]::new);
        System.out.println(Arrays.toString(merged));

        List<Integer> even = List.of(2,4,6,8,0);
        List<Integer> odd = List.of(1,3,5,7,9);
        List<Integer> total = Stream.concat(even.stream(),odd.stream()).sorted(Comparator.reverseOrder()).toList();
        System.out.println(total);

        int sums = numbers.stream().mapToInt(Integer::intValue).sum();
        int sum2 = Arrays.stream(array).sum();
        System.out.println(sums);
        System.out.println(sum2);

        Integer sum3 = numbers.stream().mapToInt(Integer::intValue).sum();
        int max = numbers.stream().max(Comparator.naturalOrder()).get();
        System.out.println(max);

        //Given a List of strings,
        // write a program to count the number of strings that start with a specific character using streams.
        long count = pets.stream().filter(p->p.startsWith("S")).count();
        System.out.println(count);

        //Write a program to convert a List of strings to uppercase using streams.
        List<String> lstUpperCase = pets.stream().map(p -> p.toUpperCase()).toList();
        System.out.println(lstUpperCase);

        //Given a List of integers, write a program to filter out the even numbers using streams.
        // Count the number of elements in a list that satisfy a specific condition using streams.
        long evenCount = numbers.stream().filter(n->n % 2 == 0).count();
        System.out.println(evenCount);

        //Write a program to find the average of a List of floating-point numbers using streams.
        List<Double> numsFloat = Arrays.asList(1.3, 2.4, 3.1, 4.2, 5.4);
        double asDouble = numsFloat.stream().mapToDouble(Double::doubleValue).average().getAsDouble();
        System.out.println(asDouble);

        //Given a List of strings, write a program to concatenate all the strings using streams.
        String collect = pets.stream().collect(Collectors.joining("+"));
        System.out.println(collect);

        //Write a program to remove duplicate elements from a List using streams.
        List<String> list = pets.stream().distinct().toList();
        System.out.println(list);

        //Given a List of objects, write a program to sort the objects based on a specific attribute using streams.
        List<Person> people = Arrays.asList(
                new Person("Alice", 21),
                new Person("Anna", 29),
                new Person("Bob", 30),
                new Person("Barbie", 56),
                new Person("Charlie", 20)
        );
        Collections.sort(people, Comparator.comparing(Person::getAge));

        //Write a program to check if all elements in a List satisfy a given condition using streams.
        boolean t = pets.stream().allMatch(p -> p.startsWith("T"));

        //Sort a list of strings in ascending order using streams
        pets.stream().sorted().forEach(System.out::println);

        //Check if a list contains a specific element using streams.
        boolean anyMatch = pets.stream().anyMatch(p -> p.contains("Suncho"));
        System.out.println(anyMatch);

        //Create a new list containing the square of each element from the original list using streams
        List<Integer> list3 = numbers.stream().map(n -> n * n).toList();

        //Find the average length of strings in a list using streams.
        OptionalDouble average = pets.stream().mapToInt(String::length).average();
        System.out.println(average);

        //Find the longest string in a list using streams.
        OptionalInt max1 = pets.stream().mapToInt(String::hashCode).max();

        //Remove null values from a list using streams.
        List<String> list4 = pets.stream().filter(Objects::nonNull).toList();

        //Find the second smallest element in a list of integers using streams.
        Optional<Integer> first = numbers.stream().distinct().sorted().skip(1).findFirst();
        System.out.println(first);

        //Find the intersection of two lists using streams
        List<Integer> list10 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> list20 = Arrays.asList(4, 5, 6, 7, 8);
        List<Integer> intersection = list1.stream()
                .filter(list2::contains)
                .toList();

        //2. Given a list of integers, find out all the numbers starting with 1.
        List<Integer> nums = Arrays.asList(12, 13, 18, 21, 90, 11);
        List<Integer> list5 = nums.stream().filter(n -> String.valueOf(n).startsWith("1")).toList();

        //3. Given a list of names, group them by their first letter, and then count the number of names in each group.
        String[] names1 = {"Alice", "Bob", "Charlie", "Amy", "Bill", "Anna"};
        Map<Character, Long> collect1 = Arrays.stream(names1)
                .collect(Collectors.groupingBy(n -> n.charAt(0), Collectors.counting()));

        // 4. Find and print duplicate numbers in an array if it contains multiple duplicates?
        int[] arr = {2,4,2,3,1,5, 5,78,3,1,5};
        Arrays.stream(arr).boxed()
                .collect(Collectors.groupingBy(a->a, Collectors.counting()))
                .entrySet().stream()
                .filter(entry->entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .forEach(System.out::println);

        // 5. How are duplicates removed from a given array in Java?
        int[] arr2 = {2,4,2,3,1,78};
        int[] distinct = Arrays.stream(arr2).distinct().toArray();

        //6. Given a list of words, filter and print the palindromes
        List<String> strings = List.of("level", "hello", "radar", "world", "deed");
        List<String> list6 = strings.stream()
                .filter(s -> s.equals(new StringBuilder(s).reverse().toString()))
                .toList();

        // 7. How do you merge two sorted arrays into a single sorted array?
        int[] array1 = {1, 3,32, 5, 7};
        int[] array22 = {2, 4, 6,62, 8, 7};
        int[] mergedArr = IntStream.concat(Arrays.stream(array1), Arrays.stream(array22))
                .distinct()
                .sorted()
                .toArray();
        System.out.println(Arrays.toString(mergedArr));

        //8. Given two lists of strings, concatenate them and remove duplicates.
        List<String> list16 = List.of("apple", "banana", "orange");
        List<String> list26 = List.of("banana", "kiwi", "grape");
        List<String> list7 = Stream.concat(list16.stream(), list26.stream()).distinct().toList();

        //10. Given a list of strings, sort them according to increasing order of their length.
        List<String> fruitss = Arrays.asList("Mango","pear" ,"Apple", "Banana", "Pineapple", "Kiwi");
        List<String> list8 = fruitss.stream().sorted(Comparator.comparing(String::length)).toList();

        //12.Partition a list of numbers into two groups: even and odd, using a custom predicate.
        List<Integer> numbers1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Map<Boolean, List<Integer>> collect2 = numbers1.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println(collect2);

        //13. Find the squares of the first three even numbers in a list.
        List<Integer> numberss = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> list9 = numberss.stream().filter(m -> m % 2 == 0)
                .sorted().limit(3).map(n -> n * n)
                .toList();

        // 14. Flatten a list of lists
        List<List<Integer>> listOfLists = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4),
                Arrays.asList(5, 6));
        List<Integer> list11 = listOfLists.stream().flatMap(List::stream)
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println(list11);

        String[] arr1 = { "a", "b", "c" };
        String[] arr28 = { "d", "e", "f" };
        String[] finalArry = Stream.concat(Stream.of(arr1), Stream.of(arr28)).toArray(String[]::new);
        String[] finalArray = Stream.concat(Arrays.stream(arr1), Arrays.stream(arr28)).toArray(String[]::new);

        System.out.println(Arrays.toString(finalArry));

        //3. Find the frequency of each element in an array.
        int[] array55 = {1, 2, 3, 2, 4, 1, 5, 2, 3, 1, 4, 4, 5};
        Map<Integer, Long> mapFrequency = Arrays.stream(array55)
                .boxed()
                .collect(Collectors.groupingBy(n->n, Collectors.counting()));

        //4. Count the total number of vowels in a collection of strings
        long count1 = pets.stream()
                .flatMapToInt(CharSequence::chars)//Flatten strings to a stream of characters
                .filter(f -> "aeiouAEIOU".indexOf(f) != -1)
                .count();

        //5. Count the occurrences of each character in a given string and return a map with character frequencies.
        String str = "sukis";
        Map<Character, Long> collect3 = str.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

        //9. Find the sum of all digits of a number.
        int number = 12345;
        int digits = String.valueOf(number).chars().map(Character::getNumericValue).sum();

        //12. Reverse each word of a string.
        String strHello = "Hello";
        StringBuilder stringBuilder = new StringBuilder(strHello).reverse();
        System.out.println(stringBuilder.toString());
    }
}

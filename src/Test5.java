import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Test5 {
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        numbers.stream().filter(number -> (number % 2 == 0)).forEach(System.out::println);

        List<String> words = Arrays.asList("java", "stream", "api", "practice");
        words.stream().map(String::toUpperCase).forEach(System.out::println);

        List<Integer> numbers1 = Arrays.asList(23, 45, 12, 89, 34, 99, 10);
        Integer maximum = numbers1.stream().max(Comparator.comparing(Integer::intValue)).get();
        Integer maxNumber = numbers1.stream().max(Integer::compareTo).orElseThrow();
        System.out.println(maximum);
        System.out.println(maxNumber);

        List<Integer> numbers2 = Arrays.asList(1, 2, 3, 4, 5, 6);
        Integer reduced = numbers2.stream().reduce(0, Integer::sum);
        System.out.println(reduced);

        int sum = numbers2.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sum);

        List<String> names = Arrays.asList("Alice", "Bob", "Andrew", "Charlie", "Alex");
        long namesWithA = names.stream().filter(name -> name.startsWith("A")).count();
        System.out.println(namesWithA);

        List<Integer> numbers3 = Arrays.asList(5, 1, 9, 3, 7, 2);
        List<Integer> reversedList = numbers3.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(reversedList);

        List<Integer> numbers4 = Arrays.asList(2, 5, 2, 8, 5, 10, 10);
        Stream<Integer> distinct = numbers4.stream().distinct();
        System.out.println(distinct.toList());

        List<String> fruits = Arrays.asList("apple", "banana", "cherry", "date");
        String strJoined = fruits.stream().collect(Collectors.joining(", "));
        System.out.println(strJoined);

        List<Integer> numbers5 = Arrays.asList(10, 25, 60, 40, 55);
        Optional<Integer> max = numbers5.stream().filter(number -> number > 50)
                .max(Comparator.comparing(Integer::intValue));
        System.out.println(max.orElse(0));

        int firstGreaterThan50 = numbers5.stream().filter(n -> n > 50).findFirst().orElse(0);
        System.out.println(firstGreaterThan50);

        List<String> names2 = Arrays.asList("Alice", "Bob", "Alex", "Charlie", "Brian");
        Map<Character, List<String>> collected = names2.stream()
                .collect(Collectors.groupingBy(name -> name.charAt(0)));
        System.out.println(collected);

        List<Integer> numbers6 = Arrays.asList(10, 25, 60, 40, 55, 80);
        Integer max1 = numbers6.stream().
                sorted(Comparator.reverseOrder()).skip(1)
                .max(Comparator.comparing(Integer::intValue))
                .orElse(0);
        System.out.println(max1);

        int secondHighest = numbers6.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Not enough numbers"));

        System.out.println(secondHighest);

        String sentence = "hello world hello java hello stream";
        Arrays.stream(sentence.split(" "))
                .collect(Collectors.groupingBy(word -> word, Collectors.counting()))
                .forEach((word, count) -> System.out.println(word + " : " + count));

        List<Integer> numbers7 = Arrays.asList(2, 3, 4, 5, 6, 7, 8, 9, 10, 11);
        List<Integer> primes = numbers7.stream().filter(Test5::isPrime).toList();
        System.out.println(primes);
    }

    public static boolean isPrime(int number){
//        if(number <= 1){
//            return false;
//        }
//        for(int i = 2; i <= Math.sqrt(number); i++){
//            if(number % i == 0){
//                return false;
//            }
//        }
//        return true;

        if (number < 2) return false;
        return IntStream.rangeClosed(2, (int) Math.sqrt(number))
                .allMatch(n -> number % n != 0);
    }
}

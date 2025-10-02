import java.util.List;
import java.util.stream.Collectors;
import java.util.*;

record Employi(String name, String department, double Salary) {}

public class Test4 {
    public static void main(String[] args){
        List<String> sentences = List.of(
            "Java streams are powerful, aren't they?",
            "I love Java Streams! Streams make Java code elegant.",
            "Streams, Streams, and more Streams!"
        );

        Map<String, Long> wordCount = sentences.stream()
                .map(sentence -> sentence.toLowerCase().replaceAll("[^a-z ]", ""))
                .flatMap(sentence -> Arrays.stream(sentence.split("\\s+")))
                .collect(Collectors.groupingBy(word -> word, Collectors.counting()));

        System.out.println(wordCount);

        List<String> topWords = wordCount.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();

        System.out.println("Top 3 frequent words: " + topWords);

        List<Employi> employees = List.of(
                new Employi("Alice", "IT", 90000),
                new Employi("Bob", "HR", 75000),
                new Employi("Charlie", "IT", 95000),
                new Employi("David", "Finance", 80000)
        );

        Map<String, List<Employi>> groupedByDept = employees.stream()
                .collect(Collectors.groupingBy(Employi::department,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> list.stream()
                                        .sorted(Comparator.comparing(Employi::Salary).reversed())
                                        .toList()
                        )));

        groupedByDept.forEach((dept, empList) -> {
            System.out.println(dept + " -> " + empList);
        });

        List<Integer> numbers = List.of(5, 3, 9, 1, 7, 9, 8);

        numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .ifPresentOrElse(
                        secondLargest -> System.out.println("Second Largest: " + secondLargest),
                        () -> System.out.println("List is empty")
                );

        Integer integer = numbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println(integer);

        List<String> words = List.of("level", "java", "madam", "stream", "racecar");
        List<String> palindromes = words.stream()
                .filter(word -> new StringBuilder(word).reverse().toString().equals(word))
                .toList();
        System.out.println(palindromes);

        List<Integer> list1 = List.of(1, 2, 3, 4, 5);
        List<Integer> list2 = List.of(4, 5, 6, 7, 8);

        List<Integer> commonNumbers = list1.stream().filter(list2::contains).toList();
        System.out.println(commonNumbers);

        String sentence = "Java Streams API provides functional-style operations on collections of elements.";

        String longestWord = Arrays.stream(sentence.split("\\s+"))
                .map(word -> word.replaceAll("[^a-zA-Z]", "")) // remove non-alphabetic characters
                .max(Comparator.comparingInt(String::length))
                .orElse("");
        System.out.println(longestWord);

        List<List<Integer>> nestedLists = List.of(
                List.of(5, 2, 8),
                List.of(3, 9),
                List.of(1, 7, 4)
        );
        List<Integer> sortedFlattenedList = nestedLists.stream()
                .flatMap(List::stream)
                .sorted()
                .toList();
        System.out.println(sortedFlattenedList);
    }
}

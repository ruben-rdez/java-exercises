package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Top3FrequentWords {
    public static void main(String[] args) {
        String paragraph = "Java is great. Java is object oriented. Java streams are powerful, and Java is fun!";

        List<Map.Entry<String, Long>> sorted = Arrays.stream(
                        paragraph.toLowerCase()
                                .replaceAll("[^a-z\\s]", "")
                                .split(" ")
                ).collect(Collectors.groupingBy(
                        word -> word,
                        Collectors.counting()
                )).entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .toList();

        List<Long> list = sorted.stream()
                .map(Map.Entry::getValue)
                .distinct()
                .limit(3)
                .toList();

        System.out.println(list);

        List<Map.Entry<String, Long>> list1 = sorted.stream()
                .filter(e -> list.contains(e.getValue()))
                .toList();

        System.out.println(list1);
    }
}

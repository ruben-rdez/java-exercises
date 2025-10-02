import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class JavaStreamFeatures {
    public static void main(String[] args){
        List<String> names = Arrays.asList("Alice", "Bob", null, "Charlie", "David", null, "Alice");
        names.stream()
                .filter(name -> name != null)
                .forEach(System.out::println);

        List<String> listNotNull = names.stream()
                .flatMap(Stream::ofNullable)
                .toList();
        System.out.println(listNotNull);

        Stream.iterate(0, n-> n + 2)
                .limit(10)
                .forEach(System.out::println);

        List<User> users = Arrays.asList(
                new User("Alice", 80000),
                new User("Bob", 90000),
                new User("Charlie", 70000),
                new User("David", 60000)
        );

        Long userResult = users.stream()
                .mapToDouble(User::getSalary)
                .boxed()
                .collect(Collectors.collectingAndThen(
                        Collectors.averagingDouble(Double::doubleValue),
                        Math::round
                ));
        System.out.println(userResult);

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 0);
        List<Integer> listTakeWhile = numbers.stream()
                .takeWhile(n -> n < 5)
                .toList();
        System.out.println(listTakeWhile);

        numbers.stream()
                .dropWhile(n -> n < 5)
                .forEach(System.out::println);

        List<Integer> listDropTake = numbers.stream()
                .dropWhile(n -> n < 3)
                .takeWhile(n -> n < 7)
                .toList();
        System.out.println(listDropTake);

        Map<String, Integer> minMaxMap = numbers.stream()
                .collect(Collectors.teeing(
                        Collectors.maxBy(Integer::compareTo),
                        Collectors.minBy(Integer::compareTo),
                        (e1, e2) -> Map.of("max", e1.get(), "min", e2.get())
                ));
        System.out.println(minMaxMap);

        Stream<Integer> stream1 = Stream.of(1, 2, 3);
        Stream<Integer> stream2 = Stream.of(4, 5, 6);
        Stream<Integer> concatStream = Stream.concat(stream1, stream2);
        int sum = concatStream.mapToInt(Integer::intValue).sum();
        System.out.println(sum);

        Map<Boolean, List<Integer>> collected = numbers.stream()
                .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        System.out.println(collected.get(Boolean.TRUE));
        System.out.println(collected.get(Boolean.FALSE));

        List<Integer> integerList = IntStream.range(1, 20).boxed().toList();
        System.out.println(integerList);

        List<Integer> integerList2 = IntStream.rangeClosed(1, 20).boxed().toList();
        System.out.println(integerList2);

    }
}

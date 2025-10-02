package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class CreateStreams {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("suki", "tutsi", "lokis", "narita");

        Stream<String> stream = names.stream();

        String[] arr = {"React", "Angular", "JavaScript"};
        Stream<String> streamArr = Arrays.stream(arr);

        Stream<Integer> integerStream = Stream.of(1,2,3,4);

        Stream<Double> limitStream = Stream.generate(Math::random).limit(5);
    }
}

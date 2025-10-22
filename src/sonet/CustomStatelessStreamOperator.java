package sonet;

import java.util.stream.Stream;

public class CustomStatelessStreamOperator {
    public static void main(String[] args) {
        Stream.of(1,2,3,4,5)
                .map(i -> i * i)
                .forEach(System.out::println);
    }

}

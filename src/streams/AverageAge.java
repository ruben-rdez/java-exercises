package streams;

import java.util.List;

public class AverageAge {

    public record Person(String name, int age) {}

    public static void main(String[] args) {
        List<Person> people = List.of(
            new Person("Alice", 30),
            new Person("Bob", 25),
            new Person("Charlie", 35),
            new Person("Suki", 4)
        );

        double avgAge = people.stream()
                .mapToInt(Person::age)
                .average()
                .orElse(0.0);

        System.out.println(avgAge);
    }
}

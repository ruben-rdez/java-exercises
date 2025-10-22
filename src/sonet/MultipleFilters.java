package sonet;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MultipleFilters {
    public static void main(String[] args) {
        List<Person> people = Arrays.asList(
                new Person("Alice", 30, "Engineer"),
                new Person("Bob", 25, "Designer"),
                new Person("Charlie", 35, "Engineer"),
                new Person("David", 28, "Manager"),
                new Person("Eve", 40, "Designer")
        );

        List<Person> result = people.stream()
                .filter(p -> p.getAge() > 30)
                .filter(p -> p.getProfession().equals("Engineer"))
                .toList();

        result.forEach(System.out::println);

        List<Person> filter = people.stream()
                .filter(p -> p.getAge() > 20 && p.getProfession().equals("Manager"))
                .toList();

        filter.forEach(System.out::println);
    }
}

class Person {
    private String name;
    private int age;
    private String profession;

    public Person(String name, int age, String profession) {
        this.name = name;
        this.age = age;
        this.profession = profession;
    }

    public int getAge() { return age; }
    public String getProfession() { return profession; }

    @Override
    public String toString() {
        return name + " (" + age + ", " + profession + ")";
    }
}
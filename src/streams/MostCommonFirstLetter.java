package streams;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class MostCommonFirstLetter {

    public record Employee(int id, String name, String department, double salary){}

    public static void main(String[] args) {
        List<Employee> employees = List.of(
            new Employee(1, "Alice", "HR", 60000),
            new Employee(2, "Bob", "IT", 75000),
            new Employee(3, "Charlie", "IT", 80000),
            new Employee(4, "David", "Finance", 90000),
            new Employee(5, "Carol", "HR", 65000),
            new Employee(6, "Frank","Operations", 44000 ),
            new Employee(7, "Wilson", "IT", 76000)
        );

        Optional<Map.Entry<Character, Long>> max = employees.stream()
                .map(employee -> employee.name().charAt(0))
                .collect(Collectors.groupingBy(
                        c -> c,
                        Collectors.counting()
                )).entrySet().stream()
                .max(Map.Entry.comparingByValue());

        System.out.println(max.get());

    }
}

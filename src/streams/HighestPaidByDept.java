package streams;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class HighestPaidByDept {

    public record Employee(int id, String name, String department, double salary) {}

    public static void main(String[] args) {
        List<Employee> employees = List.of(
            new Employee(1, "Alice", "HR", 60000),
            new Employee(2, "Bob", "IT", 75000),
            new Employee(3, "Charlie", "IT", 80000),
            new Employee(4, "David", "Finance", 90000),
            new Employee(5, "Eve", "HR", 65000)
        );

        Map<String, Optional<Employee>> collect = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.maxBy(
                                Comparator.comparing(Employee::salary)
                        )
                ));

        System.out.println(collect);
    }
}

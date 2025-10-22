package streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HighestAvgSalaryDept {

    public record Employee(int id, String name, String department, double salary) { }

    public static void main(String[] args) {
        List<Employee> employees = List.of(
            new Employee(1, "Alice", "Engineering", 90000),
            new Employee(2, "Bob", "Engineering", 95000),
            new Employee(3, "Charlie", "HR", 60000),
            new Employee(4, "David", "HR", 65000),
            new Employee(5, "Eve", "Marketing", 70000),
            new Employee(6, "Frank", "Marketing", 72000)
        );

        Map.Entry<String, Double> stringDoubleEntry = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.averagingDouble(Employee::salary)
                )).entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .orElseThrow();

        System.out.println(stringDoubleEntry);
    }
}

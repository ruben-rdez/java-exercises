package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByDepartment {

    public record Employee(Long id, String name, String department, double salary) {}

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee(1L, "Alice", "HR", 60000),
            new Employee(2L, "Bob", "IT", 75000),
            new Employee(3L, "Charlie", "IT", 80000),
            new Employee(4L, "David", "Finance", 90000),
            new Employee(5L, "Eve", "HR", 65000)
        );

        Map<String, Double> groupByDepartment = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.averagingDouble(Employee::salary)
                ));

        System.out.println(groupByDepartment);
    }
}

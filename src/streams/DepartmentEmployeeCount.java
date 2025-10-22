package streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DepartmentEmployeeCount {

    public record Employee(Long id, String name, String department, double salary) {}

    public static void main(String[] args) {
        List<Employee> employees = List.of(
            new Employee(1L, "Alice", "HR", 60000),
            new Employee(2L, "Bob", "IT", 75000),
            new Employee(3L, "Charlie", "IT", 80000),
            new Employee(4L, "David", "Finance", 90000),
            new Employee(5L, "Eve", "HR", 65000)
        );

        Map<String, Long> collect = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.counting()
                ));

        List<Map.Entry<String, Long>> list = collect.entrySet().stream()
                .filter(employee -> employee.getValue() > 1)
                .toList();

        System.out.println(list);

        List<String> list2 = collect.entrySet().stream()
                .filter(employee -> employee.getValue() > 1)
                .map(Map.Entry::getKey)
                .toList();

        System.out.println(list2);
    }
}

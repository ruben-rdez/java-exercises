package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortEmployeesBySalary {

    public record Employee(Long id, String name, double salary) {}

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1L, "Alice", 70000),
                new Employee(2L, "Bob", 50000),
                new Employee(3L, "Charlie", 60000),
                new Employee(4L, "David", 80000)
        );

        List<Employee> employeesBySalary = employees.stream()
                .sorted(Comparator.comparing(Employee::salary).reversed())
                .toList();

        System.out.println(employeesBySalary);

    }
}

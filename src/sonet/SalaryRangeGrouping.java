package sonet;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SalaryRangeGrouping {

    public record Employee(String name, double salary){}
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Alice", 45000),
                new Employee("Bob", 60000),
                new Employee("Charlie", 75000),
                new Employee("David", 85000),
                new Employee("Eve", 95000),
                new Employee("Frank", 120000)
        );

        Map<String, List<Employee>> collect = employees.stream()
                .collect(Collectors.groupingBy(
                        SalaryRangeGrouping::getSalaryRange
                ));

        System.out.println(collect);
    }

    private static String getSalaryRange(Employee e) {
        if (e.salary() < 50000) {
            return "LOW";
        } else if (e.salary() <= 100000) {
            return "MEDIUM";
        } else {
            return "HIGH";
        }
    }
}

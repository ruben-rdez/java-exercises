package sonet;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeesWith3Departments {

    public record WorkRecord(String employeeName, String departmentName) { }

    public static void main(String[] args) {
        List<WorkRecord> workRecords = List.of(
                new WorkRecord("Alice", "HR"),
                new WorkRecord("Alice", "Finance"),
                new WorkRecord("Alice", "IT"),
                new WorkRecord("Bob", "IT"),
                new WorkRecord("Bob", "Finance"),
                new WorkRecord("Charlie", "HR"),
                new WorkRecord("Charlie", "Finance"),
                new WorkRecord("Charlie", "IT"),
                new WorkRecord("David", "HR")
        );

        List<String> list = workRecords.stream()
                .collect(Collectors.groupingBy(
                        WorkRecord::employeeName
                ))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue().size() >= 3)
                .map(Map.Entry::getKey)
                .toList();

        System.out.println(list);
    }
}

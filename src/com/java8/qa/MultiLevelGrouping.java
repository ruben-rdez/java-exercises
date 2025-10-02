package com.java8.qa;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employeeee {
    String name;
    String department;
    int salary;

    Employeeee(String name, String department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String toString() {
        return name + " ($" + salary + ")";
    }
}

public class MultiLevelGrouping {
    public static void main(String[] args) {
        List<Employeeee> employees = List.of(
                new Employeeee("Alice", "IT", 70000),
                new Employeeee("Bob", "HR", 50000),
                new Employeeee("Charlie", "IT", 90000),
                new Employeeee("David", "HR", 60000),
                new Employeeee("Eve", "Finance", 80000)
        );

        Map<String, Map<String, List<Employeeee>>> grouped = employees.stream()
                .collect(Collectors.groupingBy(e -> e.department,
                        Collectors.groupingBy(e -> e.salary > 60000 ? "High Salary" : "Low Salary")));
        System.out.println(grouped);
    }
}

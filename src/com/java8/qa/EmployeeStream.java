package com.java8.qa;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class EmployeeStream {
    public static void main(String[] args){
        List<Employee> employees = Arrays.asList(
                new Employee("Alice",30,50000),
                new Employee("Bob", 45, 70000),
                new Employee("Charlie", 35, 60000),
                new Employee("David", 25, 40000)
        );

        // Get employees earning more than 50K and sort by age
        List<String> highEarners = employees.stream()
                .filter(e -> e.salary > 50000)
                .sorted(Comparator.comparingInt(e -> e.age))
                .map(e -> e.name)
                .toList();
        System.out.println(highEarners);
    }
}

package com.java8.qa;

import java.util.*;
import java.util.stream.Stream;

class Employeee {
    String name;
    Integer salary;

    Employeee(String name, Integer salary){
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return name + " ($" + (salary == null ? "N/A" : salary) + ")";
    }
}
public class SortingWithNulls {
    public static void main(String[] args){
        List<Employeee> employees = List.of(
            new Employeee("Alice", 50000),
            new Employeee("Bob", null),
            new Employeee("Charlie", 70000),
            new Employeee("David", null)
        );

        List<Employeee> sorted = employees.stream()
                .sorted(Comparator.comparing(e -> e.salary,
                        Comparator.nullsLast(Comparator.naturalOrder())))
                .toList();
        System.out.println(sorted);
    }
}

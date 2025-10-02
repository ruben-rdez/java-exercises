package com.java8.qa;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CustomOrderSorting {
    public static void main(String[] args) {
        List<String> days = List.of("Tuesday", "Monday", "Friday", "Wednesday");
        List<String> order = List.of("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday");
        Map<String, Integer> orderMap = new HashMap<>();
        for(int i = 0; i < order.size(); i++){
            orderMap.put(order.get(i), i);
        }

        List<String> sortedDays = days.stream()
                .sorted(Comparator.comparingInt(orderMap::get))
                .toList();
        System.out.println(sortedDays);
    }
}

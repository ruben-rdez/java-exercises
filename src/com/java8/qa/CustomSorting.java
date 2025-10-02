package com.java8.qa;

import java.util.Comparator;
import java.util.List;

public class CustomSorting {
    public static void main(String[] args){
        List<String> words = List.of("banana", "apple", "cherry", "blueberry");
        List<String> wordsSorted = words.stream()
                .sorted(Comparator.comparingInt(String::length).thenComparing(Comparator.naturalOrder()))
                .toList();
        System.out.println(wordsSorted);
    }
}

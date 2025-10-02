package com.java8.qa;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Test {
    public static void main(String[] args){

        //Java program to count the ocurrence of each character in a string
        String input ="ilovesukitutsilokis";
        String[] array = input.split("");
        Map<String, Long> map = Arrays.stream(array)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(map);

        //Java program to find all duplicate elements from a given string
        String input2 ="ilovesukitutsilokis";
        String[] array2 = input.split("");
        List<String> list = Arrays.stream(array)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .filter(x -> x.getValue() > 1)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println(list);

        //Java program to find all non-duplicate elements from a given string
        String input3 ="ilovesukitutsilokis";
        List<String> list3 = Arrays.stream(input3.split(""))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .filter(x -> x.getValue() == 1)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println(list3);

        //Java program to find the first non-duplicate element from a given string
        String input4 ="ilovesukitutsilokis";
        String string4 = Arrays.stream(input4.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(x -> x.getValue() == 1)
                .findFirst()
                .get().getKey();
        System.out.println(string4);

        //Java program to find second-highest number from given array
        int[] numbers = {5,9,11,2,8,21,1};
        Integer second = Arrays.stream(numbers).boxed()
                .sorted(Collections.reverseOrder())
                .skip(1)
                .findFirst()
                .get();
        System.out.println(second);

        //Java program to find longest string from given array
        String[] strArray = {"lokis", "tutsis", "sukis", "naritas"};
        String longest = Arrays.stream(strArray)
                .reduce((x1, x2) -> x1.length() > x2.length() ? x1 : x2)
                .get();
        System.out.println(longest);

        String first = Arrays.stream(strArray)
                .sorted(Comparator.comparing(String::length).reversed()).findFirst().get();
        System.out.println(first);

        //Java program to find all elements from array that starts with 1
        int[] numbers2 = {5,9,11,2,8,21,1};
        int[] array1 = Arrays.stream(numbers2)
                .filter(n -> String.valueOf(n).startsWith("1")).toArray();
        System.out.println(Arrays.toString(array1));

        //Java program using String.join method
        List<String> nums = Arrays.asList("1","2","3","4");
        String join = String.join("-", nums);
        System.out.println(join);

        //Skip and limit methods use case based
        IntStream.rangeClosed(1,10)
                .skip(1)
                .limit(8)
                .forEach(System.out::println);

    }
}

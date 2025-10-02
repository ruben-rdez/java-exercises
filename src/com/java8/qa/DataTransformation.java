package com.java8.qa;

import java.util.List;
import java.util.stream.Stream;

public class DataTransformation {
    public static void main(String[] args){
        Stream<String> stream1 = Stream.of("a", "b", "c", "d");
        List<String> list = stream1.map(x -> x.toUpperCase()).toList();
        System.out.println(list);

    }
}

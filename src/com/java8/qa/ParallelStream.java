package com.java8.qa;

import java.util.stream.IntStream;

public class ParallelStream {
    public static void main(String[] args){
        int sum = IntStream.range(1, 1000)
                .parallel()
                .sum();
        System.out.println("Sum: " + sum);
    }
}

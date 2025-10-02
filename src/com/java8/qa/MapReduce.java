package com.java8.qa;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MapReduce {
    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(3,7,8,1,5,9);
        int sum = numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sum);

        int su = 0;
        for(int n: numbers){
            su = su + n;
        }
        System.out.println(su);

        int[] array = {3,7,8,1,5,9};
        int sumi = 0;
        for(int m = 0; m < array.length; m++){
            sumi = sumi + array[m];
        }
        System.out.println(sumi);

        Integer reduce = numbers.stream().reduce(0, (a, b) -> a + b);
        System.out.println(reduce);

        Integer reduceOpt = numbers.stream().reduce(Integer::sum).get();
        System.out.println(reduceOpt);

        Integer product = numbers.stream().reduce(1, (a, b) -> a * b);
        System.out.println(product);

        Integer maxValue = numbers.stream().reduce(0, (a, b) -> a > b ? a : b);
        System.out.println(maxValue);

        Integer maxi = numbers.stream().reduce(Integer::max).get();
        System.out.println(maxi);

        List<String> words = Arrays.asList("Suki", "Tutsis", "Loki", "Naritas");
        String longestWord = words.stream()
                .reduce((w1, w2) -> w1.length() > w2.length() ? w1 : w2)
                .get();
        System.out.println(longestWord);
    }
}

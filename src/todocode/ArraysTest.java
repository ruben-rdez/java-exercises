package todocode;

import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;

public class ArraysTest {
    public static void main(String[] args) {
        int[] numbers = {4, 7, 1, 8, 2};
        Arrays.stream(numbers);
        System.out.println("Original array: " + Arrays.toString(numbers));

        String[] fruits = {"apple", "banana", "cherry", "date"};
        Arrays.stream(fruits);
        System.out.println("Original array: " + Arrays.toString(fruits));

        int total = Arrays.stream(numbers).sum();
        System.out.println("Sum of numbers: " + total);

        int[] nums = {1, 2, 3, 4, 5, 6, 7, 8};
        Arrays.stream(nums)
                .filter(num -> num % 2 == 0)
                .forEach(num -> System.out.println(num + " "));

        String[] names = {"juan", "ana", "pedro", "maria"};
        Arrays.stream(names).map(String::toUpperCase)
                .forEach(name -> System.out.print(name + " "));

        int[] numeros = {5, 3, 8, 3, 1, 5, 8, 9};
        List<Integer> sortedFiltered = Arrays.stream(numeros).distinct().sorted().boxed().toList();
        System.out.println("\nSorted and distinct numbers: " + sortedFiltered);

        double[] values = {8.5, 6.7, 9.0, 7.3};
        DoubleSummaryStatistics stats =  Arrays.stream(values)
                .summaryStatistics();

        System.out.println("Cantidad de elementos: " + stats.getCount());
        System.out.println("Suma total: " + stats.getSum());
        System.out.println("Promedio: " + stats.getAverage());
        System.out.println("Valor mínimo: " + stats.getMin());
        System.out.println("Valor máximo: " + stats.getMax());
    }
}

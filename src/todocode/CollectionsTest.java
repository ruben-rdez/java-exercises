package todocode;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CollectionsTest {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("apple", "banana", "apple", "orange", "banana", "melon");
        long count = fruits.stream().distinct().count();
        System.out.println("Number of distinct fruits: " + count);

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> evenNumbers = numbers.stream().filter(num -> num % 2 == 0).toList();
        System.out.println("Even numbers: " + evenNumbers);

        List<String> names = Arrays.asList("john", "paul", "george", "ringo");
        List<String> namesUpperCase = names.stream().map(String::toUpperCase).toList();
        System.out.println("Names in uppercase: " + namesUpperCase);

        List<Pet> pets = Arrays.asList(
            new Pet("Buddy", 5),
            new Pet("Max", 4),
            new Pet("Charlie", 2),
            new Pet("Daisy", 1),
            new Pet("Bella", 4)
        );

        Map<Integer, List<String>> petsByAge = pets.stream()
                .collect(Collectors.groupingBy(Pet::getAge,
                        Collectors.mapping(Pet::getName, Collectors.toList())));
        System.out.println("Pets grouped by age: " + petsByAge);

        List<String> words = Arrays.asList("java", "stream", "collections", "api", "lambda");
        String longestWord = words.stream().
                reduce("", (a, b) -> a.length() >= b.length() ? a : b);
        System.out.println("Longest word: " + longestWord);

        List<String> frutas = Arrays.asList("apple", "banana", "apple", "orange", "banana",
                "apple", "melon", "banana", "melon", "melon");

        Map<String, Long> fruitCount = frutas.stream()
                .collect(Collectors.groupingBy(fruit -> fruit, Collectors.counting()));
        System.out.println("Fruit count: " + fruitCount);

        List<String> palabras = Arrays.asList("apple", "apricot", "banana", "blueberry", "cherry", "clementine");
        Map<String, Long> groupByFirstLetter = palabras.stream()
                .collect(Collectors.groupingBy(
                        palabra -> palabra.substring(0, 1).toUpperCase(),
                        Collectors.counting()));
        System.out.println("Words grouped by first letter: " + groupByFirstLetter);

        List<Student> students = Arrays.asList(
                new Student("Alice", "Engineering", 87.5),
                new Student("Bob", "Engineering", 91.0),
                new Student("Carol", "Medicine", 95.0),
                new Student("David", "Medicine", 89.0),
                new Student("Eve", "Law", 92.0),
                new Student("Frank", "Law", 78.0)
        );

        Map<String, Student> groupStudentByMajor =  students.stream()
                .collect(Collectors.groupingBy(Student::getMajor,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparingDouble(Student::getGrade)),
                                Optional::get
                        )
               ));

        groupStudentByMajor.forEach((major, student) -> {
            System.out.println("Major: " + major + ", Top Student: " + student.getName() +
                    ", Grade: " + student.getGrade());
        });

        List<Product> products = Arrays.asList(
                new Product("TV", "Electronics", 1200.0),
                new Product("Laptop", "Electronics", 1500.0),
                new Product("Banana", "Grocery", 1.2),
                new Product("Apple", "Grocery", 1.5),
                new Product("Shampoo", "Personal Care", 5.5),
                new Product("Perfume", "Personal Care", 55.0)
        );

        Map<String, Product> groupByCategory = products.stream().collect(
                Collectors.groupingBy(Product::getCategory,
                Collectors.collectingAndThen(
                        Collectors.maxBy(Comparator.comparingDouble(Product::getPrice)),
                        Optional::get
                )));

        groupByCategory.forEach((category, product) -> {
            System.out.println("Category: " + category + ", Most Expensive Product: " + product.getName() +
                    ", Price: " + product.getPrice());
        });

        List<Customer> customers = Arrays.asList(
                new Customer("Alice", Arrays.asList(
                        new Order("TV", 1, 1200.0),
                        new Order("Laptop", 1, 1500.0)
                )),
                new Customer("Bob", Arrays.asList(
                        new Order("Banana", 10, 1.2),
                        new Order("Apple", 5, 1.5)
                )),
                new Customer("Charlie", Arrays.asList(
                        new Order("Shampoo", 3, 5.5),
                        new Order("Perfume", 1, 55.0),
                        new Order("TV", 1, 1200.0)
                )));

        Map<String, Double> highValueCustomers = customers.stream()
                .collect(Collectors.toMap(
                        Customer::getName,
                        customer -> customer.getOrders().stream()
                                .mapToDouble(order -> order.getTotalPrice())
                                .sum()
                ))
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 1000.0)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue
                ));

        highValueCustomers.forEach((name, total) -> {
            System.out.println("Customer: " + name + ", Total Spent: " + total);
        });

        DoubleSummaryStatistics statistics = customers.stream()
                .flatMap(customer -> customer.getOrders().stream())
                .collect(Collectors.summarizingDouble(Order::getTotalPrice));

        System.out.println("Total Spent by All Customers: " + statistics.getSum());
        System.out.println("Average Spent by All Customers: " + statistics.getAverage());
    }
}

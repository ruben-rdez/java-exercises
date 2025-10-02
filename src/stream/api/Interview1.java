package stream.api;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Interview1 {

    record Customer(Long id, String name, String country){}

    public static void main(String[] args) {
        List<Customer> customers = List.of(
                new Customer(1L, "John Doe", "Japan"),
                new Customer(2L, "Jane Smith", "UK"),
                new Customer(3L, "Alice Johnson", "Korea"),
                new Customer(4L, "Bob Brown", "Japan"),
                new Customer(5L, "Charlie Davis", "UK")
        );

        Predicate<Customer> filterByCountry = customer -> customer.country().equals("Korea");
        Predicate<Customer> filterByName = customer -> customer.name().startsWith("J");

        List<Customer> customersByCountry = customers.stream()
                .filter(filterByCountry)
                .toList();
        System.out.println("Customers from Korea: " + customersByCountry);

        List<Customer> customersByName = customers.stream()
                .filter(filterByName)
                .toList();
        System.out.println("Customers with name starting with 'A': " + customersByName);

        Map<String, List<Customer>> groupingByName = customers
                .stream()
                .collect(Collectors.groupingBy(Customer::name));
        System.out.println("Grouping by name: " + groupingByName);

        Map<String, Long> groupingByCountry =
                customers
                        .stream()
                        .collect(Collectors.groupingBy(Customer::country, Collectors.counting()));
        System.out.println("Grouping by country: " + groupingByCountry);

        Map<String, List<String>> groupingByNameCountry = customers.stream().collect(Collectors.groupingBy(Customer::country,
                Collectors.mapping(Customer::name, Collectors.toList())));
        System.out.println("Grouping by country and mapping to names: " + groupingByNameCountry);

        Stream<String> namesUpperCase = customers
                .stream()
                .map(customer -> customer.name.toUpperCase());
        System.out.println("Names in uppercase: " + namesUpperCase.toList());

        List<Customer> listID = customers.stream().filter(customer -> customer.id > 2).toList();
        System.out.println("Customers with ID greater than 2: " + listID);

        Stream<Customer> sortedByCountry = customers.stream().sorted(Comparator.comparing(Customer::country).reversed());
        System.out.println("Customers sorted by country: " + sortedByCountry.toList());

        boolean anyFromJapan = customers
                .stream()
                .anyMatch(customer -> customer.country.equals("Japan"));
        System.out.println("Any customer from Japan: " + anyFromJapan);

        customers
                .stream()
                .filter(customer -> customer.country.startsWith("K"))
                .findFirst()
                .ifPresent(customer -> System.out.println("First customer from K: " + customer));

        Map<Character, Long> groupingByAndCounting= customers
                .stream()
                .collect(Collectors.groupingBy(customer -> customer.name.charAt(0),
                                                                    Collectors.counting()));
        System.out.println("Grouping by first character of name and counting: " + groupingByAndCounting);

        Map<String, List<Customer>> groupingByContinent = customers.stream()
                .collect(Collectors.groupingBy(customer -> Objects.equals(customer.country,
                        "Korea") ? "Asia" : "Europe"));
        System.out.println("Grouping by continent: " + groupingByContinent);

        String joiningByName = customers.stream().map(customer -> customer.name.toLowerCase()).sorted().collect(Collectors.joining());
        System.out.println("Joining names in lowercase: " + joiningByName);
    }
}

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorDemo {
    public static void main(String[] args){

        //1. Sort the strings based on their length in ascending order
        List<String> fruits = Arrays.asList("apple", "cherry", "banana", "pineapple", "kiwi", "elderberry");
        fruits.stream().sorted(Comparator.comparingInt(String::length)).forEach(System.out::println);
        Collections.sort(fruits, Comparator.comparingInt(String::length).reversed());
        System.out.println(fruits);

        // 2.Sort the list of integers in descending order and print the result
        List<Integer> nums = Arrays.asList(3,2,90,34,21,12);
        nums.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
        nums.sort(Comparator.reverseOrder());
        System.out.println(nums);

        // 3.Sort the list of employees based on their age in ascending order and print the result
        List<Person> people = Arrays.asList(
                new Person("Alice", 21),
                new Person("Anna", 29),
                new Person("Bob", 30),
                new Person("Barbie", 56),
                new Person("Charlie", 20)
        );
        Collections.sort(people, Comparator.comparing(Person::getAge));
        System.out.println(people);
        people.stream().sorted(Comparator.comparing(Person::getAge)).forEach(System.out::println);

        // 4.Sort the list of people based on their age in ascending order.
        // If the ages are the same, compare by name. Print the result.
        people.sort(Comparator.comparing(Person::getAge).thenComparing(Person::getName));
        System.out.println(people);

        // 5.Sort the list of strings based on the index of the first occurrence of "e" in each string
        // and print the result
        fruits.sort(Comparator.comparing(f->f.indexOf("e")));
        System.out.println(fruits);

        //6. Sort a list of strings ignoring case sensitivity using a case-insensitive comparator.
        List<String> fruitsMix = Arrays.asList("APPLE", "cherry", "baNaNa", "pineapple", "KiWI", "elderberry");
        Comparator<String> caseInsensitiveComp = String.CASE_INSENSITIVE_ORDER;
        fruitsMix.sort(caseInsensitiveComp);
        System.out.println(fruitsMix);

        //7. Sort a list of dates in ascending order using the comparing() method with a lambda expression.
        List<LocalDate> dates = Arrays.asList(
                LocalDate.of(2023, 5, 10),
                LocalDate.of(2023, 3, 15),
                LocalDate.of(2023, 7, 1)
        );
        dates.sort(Comparator.comparing(date -> date));
        System.out.println(dates);
    }
}

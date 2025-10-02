package functional;

import java.util.function.BiFunction;
import java.util.function.Function;

public class MethodReference {
    public static void main(String[] args) {

        Function<Integer, String> function = String::valueOf;
        String result = function.apply(34);
        System.out.println(result);

        Person person = new Person();
        person.name = "Suki";
        person.salutation();

        Runnable salutation = person::salutation;
        salutation.run();

        BiFunction<String, Double, Person> personBiFunction = Person::new;
        Person person1 = personBiFunction.apply("Suki", 88.0);
        System.out.println(person1.name + " " + person1.age);
    }
}

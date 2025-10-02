package com.java8.qa;

import java.util.Optional;

public class OptionalExample {
    public static void main(String[] args) {
        Optional<String> nonEmptyOptional = Optional.of("Hello, Optional!");
        Optional<String> emptyOptional = Optional.empty();

        System.out.println(nonEmptyOptional);
        System.out.println(emptyOptional);

        String value = Math.random() > 0.5 ? "Hello" : null;
        Optional<String> optionalValue = Optional.ofNullable(value);
        System.out.println(optionalValue);

        Optional<String> optional = Optional.ofNullable(null);
        System.out.println(optional.isPresent());
        System.out.println(optional.isEmpty());

        Optional<String> optionally = Optional.of("Hello");
        optionally.ifPresent(val -> System.out.println("Value: " + val));

        Optional<String> option = Optional.empty();
        String result1 = option.orElse("Default value");
        String result2 = option.orElseGet(() -> "Computed value");
        //String result3 = option.orElseThrow(() -> new RuntimeException("No value found"));

        System.out.println(result1);
        System.out.println(result2);
        //System.out.println(result3);

        Optional<String> optional2 = Optional.of("hello");
        Optional<String> upperCaseOptional = optional2.map(String::toUpperCase);
        System.out.println(upperCaseOptional);

        Optional<Optional<String>> nestedOptional = Optional.of(Optional.of("Hello"));

        // Using map (returns Optional<Optional<String>>)
        Optional<Optional<String>> mapped = nestedOptional.map(v -> v.map(String::toUpperCase));

        // Using flatMap (returns Optional<String>)
        Optional<String> flatMapped = nestedOptional.flatMap(va -> va.map(String::toUpperCase));

        System.out.println(mapped);    // Output: Optional[Optional[HELLO]]
        System.out.println(flatMapped);

        Optional<String> optionall = Optional.of("hello");

        Optional<String> filtered = optionall.filter(vu -> vu.length() > 3);

        System.out.println(filtered);
    }
}

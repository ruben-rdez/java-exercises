package com.java8.qa;

import java.util.List;
import java.util.stream.Collector;

public class CustomCollector {
    public static void main(String[] args) {
        List<String> names = List.of("Alice", "Bob", "Charlie");

        // Custom Collector to concatenate names with prefix and suffix
        Collector<CharSequence, ?, String> customCollector =
                Collector.of(
                        () -> new StringBuilder("Names: "),   // Supplier
                        (sb, name) -> sb.append(name).append(", "), // Accumulator
                        (sb1, sb2) -> sb1.append(sb2), // Combiner (for parallel streams)
                        sb -> sb.substring(0, sb.length() - 2) + "." // Finisher
                );

        String result = names.stream().collect(customCollector);
        System.out.println(result);  // Output: Names: Alice, Bob, Charlie.
    }
}

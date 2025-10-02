package com.java8.qa;

import java.util.Optional;

public class OptionalRealWorld {
    public static Optional<String> getUsername(int id) {
        if (id == 1) return Optional.of("Alice");
        return Optional.empty(); // Better than returning null!
    }

    public static void main(String[] args) {
        Optional<String> username = getUsername(2);

        // Use ifPresentOrElse (Java 9+)
        username.ifPresentOrElse(
                user -> System.out.println(user.toUpperCase()),
                () -> System.out.println("No user found!")
        );
    }
}

package todocode;

import java.util.List;

public class FindRole {
    public static void main(String[] args) {
        List<String> roles = List.of("ADMIN");
        String role = roles.stream()
                .filter("ADMIN"::equals)
                .findFirst()
                .orElseGet(() ->
                        roles.stream()
                                .filter("USER"::equals)
                                .findFirst()
                                .orElseThrow(() -> new IllegalStateException("No role"))
                );

        System.out.println("Role: " + role);
    }
}

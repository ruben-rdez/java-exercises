package support;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Calculator add = Integer::sum;
        System.out.println("Sum: " + add.operate(7, 4));

        List<String> names = new ArrayList<>(List.of("Suki", "Tutsi", "Lokis", "Narita"));
        names.stream().filter(name -> name.startsWith("S")).forEach(System.out::println);
    }
}

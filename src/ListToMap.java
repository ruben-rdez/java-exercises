import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ListToMap {

    public record Persona(String name, int age) {}

    public static void main(String[] args) {
        List<Persona> personas = List.of(
            new Persona("Alice", 30),
            new Persona("Bob", 25),
            new Persona("Charlie", 35));

        Map<String, Integer> mapPersonas = personas.stream()
                .collect(Collectors.toMap(
                        Persona::name,
                        persona -> persona.age,
                        (existing, replacement) -> existing
                ));

        System.out.println(mapPersonas);

    }
}

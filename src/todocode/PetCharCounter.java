package todocode;

import java.util.Arrays;
import java.util.*;
import java.util.stream.Collectors;

public class PetCharCounter {
    public static void main(String[] args) {
        List<String> pets = Arrays.asList("Suki", "Tutsis", "Lokis", "Nara", "Suncho", "Kixpo");
        char searchCharacter = 'k';

        Map<String, Integer> counter = countCharacter(pets, searchCharacter);

        counter.forEach((pet, total) ->
            System.out.println(pet + " -> " + total));
    }

    private static Map<String, Integer> countCharacter(List<String> pets, char searchCharacter) {
        return pets.stream()
                .collect(Collectors.toMap(
                        pet -> pet,
                        pet -> (int) pet.toLowerCase()
                                .chars()
                                .filter(c -> c == Character.toLowerCase(searchCharacter))
                                .count()
                ));
    }
}

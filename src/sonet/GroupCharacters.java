package sonet;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupCharacters {
    public static void main(String[] args) {
        List<Character> chars = List.of('A', 'b', '3', 'Z', 'x', '#', '7', 'm', '@');

        Map<String, List<Character>> collect = chars.stream()
                .collect(Collectors.groupingBy(
                        GroupCharacters::getCharCategory
                ));

        System.out.println(collect);
    }

    private static String getCharCategory(Character character) {
        if (Character.isUpperCase(character)) {
            return "UPPERCASE";
        } else if (Character.isLowerCase(character)) {
            return "LOWERCASE";
        } else if (Character.isDigit(character)) {
            return "DIGIT";
        } else {
            return "SPECIAL_CHARACTER";
        }
    }
}

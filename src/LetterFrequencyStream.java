import java.util.Map;
import java.util.stream.Collectors;

public class LetterFrequencyStream {
    public static void main(String[] args) {
        String text = "Sukis and Tutsis";
        Map<Character, Long> result = countLetterFrequency(text);

        result.forEach((letter, count) -> {;
            System.out.println(letter + ": " + count);
        });
    }

    public static Map<Character, Long> countLetterFrequency(String input){
       return input.toLowerCase()
                   .chars()
                   .filter(Character::isLetter)
                   .mapToObj(c -> (char) c)
                   .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
    }
}

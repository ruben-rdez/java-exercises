import java.util.HashMap;
import java.util.Map;

public class LetterFrequency {
    public static void main(String[] args) {
        String text = "Sukis and Tutsis";
        Map<Character, Long> result = countLetterFrequency(text);

        result.forEach((letter, count) -> {;
            System.out.println(letter + ": " + count);
        });
    }

    public static Map<Character, Long> countLetterFrequency(String input){
        Map<Character, Long> frequencyMap = new HashMap<>();
        for(char c: input.toLowerCase().toCharArray()){
            if(Character.isLetter(c)){
                frequencyMap.put(c, frequencyMap.getOrDefault(c, 0L) + 1);
            }
        }
        return frequencyMap;
    }
}

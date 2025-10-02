package sonet;

import java.util.HashMap;
import java.util.Set;

public class CharactersCount {
    public static void main(String[] args) {
        duplicateCharacterCount("Learn Java Programming");
    }

    private static void duplicateCharacterCount(String input) {
        HashMap<Character, Integer> charCountMap = new HashMap<>();
        char[] strArray = input.toCharArray();
        for (char c : strArray) {
            if (c != ' ') { // Ignoring spaces
                if (charCountMap.containsKey(c)) {
                    charCountMap.put(c, charCountMap.get(c) + 1);
                } else {
                    charCountMap.put(c, 1);
                }
            }
        }
        Set<Character> charsInString = charCountMap.keySet();
        System.out.println("Duplicate Characters in :" + input);
        for (Character ch : charsInString) {
            if (charCountMap.get(ch) > 1) {
                System.out.println(ch + " : " + charCountMap.get(ch));
            }
        }
    }
}

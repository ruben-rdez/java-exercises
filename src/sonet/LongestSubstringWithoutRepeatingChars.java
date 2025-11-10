package sonet;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class LongestSubstringWithoutRepeatingChars {
    public static void main(String[] args) {
        String s = "abcabcbb";
        System.out.println("Length of longest substring without repeating characters: "
                + lengthOfLongestSubstringV2(s));
    }

    private static int lengthOfLongestSubstring(String s) {
        int len =0, start =0, end =0, maxLen =s.length();
        HashSet set = new HashSet<>();

        while(end < maxLen){
            while(set.contains(s.charAt(end)) && start < end){
                set.remove(s.charAt(start));
                start++;
            }
            set.add(s.charAt(end));
            len =Math.max(len, end - start + 1);
            end++;
        }
        return len;
    }

    private static int lengthOfLongestSubstringV2(String s) {
        // Handle edge cases
        if (s == null || s.isEmpty()) {
            return 0;
        }

        int maxLength = 0;
        int start = 0;
        // Use HashMap to store character positions for better efficiency
        Map<Character, Integer> charIndexMap = new HashMap<>();

        for (int end = 0; end < s.length(); end++) {
            char currentChar = s.charAt(end);

            // If character exists and is within current window, move start
            if (charIndexMap.containsKey(currentChar) &&
                    charIndexMap.get(currentChar) >= start) {
                start = charIndexMap.get(currentChar) + 1;
            }

            // Update character's latest position
            charIndexMap.put(currentChar, end);

            // Update max length
            maxLength = Math.max(maxLength, end - start + 1);
        }

        return maxLength;
    }
}

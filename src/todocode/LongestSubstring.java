package todocode;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstring {
    public static void main(String[] args) {
        //Dado un String, encuentra la longitud de la subcadena más larga que no contiene
        //caracteres repetidos.

        System.out.println(lengthOfLongestSubstring("abcabcbb")); // 3
        System.out.println(lengthOfLongestSubstring("bbbbb"));    // 1
        System.out.println(lengthOfLongestSubstring("pwwkew"));   // 3
        System.out.println(lengthOfLongestSubstring(""));         // 0
        System.out.println(lengthOfLongestSubstring("a"));        // 1
        System.out.println(lengthOfLongestSubstring("abba"));     // 2
    }

    public static int lengthOfLongestSubstring(String s){
        Set<String> setLongest = new HashSet<>();
        int left = 0, right = 0, maxLength = 0;

        while(right < s.length()) {
            String currentChar = String.valueOf(s.charAt(right));
            if (!setLongest.contains(currentChar)) {
                setLongest.add(currentChar);
                maxLength = Math.max(maxLength, right - left + 1);
                right++;
            } else {
                setLongest.remove(String.valueOf(s.charAt(left)));
                left++;
            }
        }
        return maxLength;
    }
}

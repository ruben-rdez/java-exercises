package hackerrank;

import java.util.HashSet;
import java.util.Set;

public class CadenaMasLarga {
    public static void main(String[] args) {
        String str = "sukisuk";
        System.out.println("Longest substring without repeating characters: " + longestSubstring(str));
    }

    public static String longestSubstring(String str) {
        int n = str.length();
        String longestSubstr = "";
        Set<String> setLongest = new HashSet<>();

        for(int len = 1; len <= n; len++) { // Length of substring
            for(int i = 0; i + len <= n; i++) { // Extract substrings
                String sub = str.substring(i, i + len);
                if(setLongest.contains(sub) && sub.length() > longestSubstr.length()) {
                    longestSubstr = sub;
                }
                setLongest.add(sub);
            }
        }
        return longestSubstr;
    }
}

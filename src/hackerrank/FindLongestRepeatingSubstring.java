package hackerrank;

import java.util.HashSet;

public class FindLongestRepeatingSubstring {
    public static void main(String[] args) {
        String s = "banana";
        System.out.println("The Longest Repeated Substring is : " +
                findLongestRepeatedSubstring(s));
    }

    public static String findLongestRepeatedSubstring(String s) {
        int n = s.length();
        String longest = "";
        HashSet<String> hashSet = new HashSet<>();

        for (int len = 1; len < n; len++) {  // Length of substring
            for (int i = 0; i + len <= n; i++) {  // Extract substrings
                String sub = s.substring(i, i + len);
                if (hashSet.contains(sub) && sub.length() > longest.length()) {
                    longest = sub;
                }
                hashSet.add(sub);
            }
        }
        return longest;
    }
}

package sonet;

import java.util.HashSet;
import java.util.Set;

public class Pangram {
    public static void main(String[] args) {
        String sentence = "The quick brown fox jumps over the lazy dog";
        boolean isPangram = checkPangram(sentence);
        if (isPangram) {
            System.out.println("The sentence is a pangram.");
        } else {
            System.out.println("The sentence is not a pangram.");
        }
    }

    public static boolean checkPangram(String sentence) {
        String alphabet = "abcdefghijklmnopqrstuvwxyz";
        sentence = sentence.toLowerCase();
        for (char ch : alphabet.toCharArray()) {
            if (sentence.indexOf(ch) == -1) {
                return false;
            }
        }
        return true;
    }

    public static boolean isPangram(String str){
        str = str.toLowerCase();
        Set<Character> setPangram = new HashSet<>();

        for(char c: str.toCharArray()){
            if(c >= 'a' && c <= 'z'){
                setPangram.add(c);
            }
        }
        return setPangram.size() == 26;
    }
}

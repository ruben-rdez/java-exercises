package sonet;

public class CountVowelsConsonants {
    public static void main(String[] args) {
        String input = "Tutsis and Sukis best friends";
        countVowelsAndConsonants(input);
    }

    private static void countVowelsAndConsonants(String input) {
        int vowels = 0, consonants = 0;
        input = input.toLowerCase();
        for(char c: input.toCharArray()){
            if(c >= 'a' && c <= 'z'){
                if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
    }
}

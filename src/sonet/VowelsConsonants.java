package sonet;

public class VowelsConsonants {
    public static void main(String[] args) {
        String input = "Suki and Tutsis are the best friends 88";
        int vowels = 0, consonants = 0, somethingElse = 0;

        for(char c: input.toLowerCase().toCharArray()){
            if ( c >= 'a' && c <= 'z'){
                if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                    vowels++;
                } else {
                    consonants++;
                }
            } else{
                somethingElse++;
            }
        }
        System.out.println("Number of vowels: " + vowels);
        System.out.println("Number of consonants: " + consonants);
        System.out.println("Number of something else: " + somethingElse);
    }
}

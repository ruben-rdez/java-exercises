package todocode;

public class VowelsConsonants {
    public static void main(String[] args) {
        String input = "interview8";
        input = input.toLowerCase();

        int vowelCount = 0;
        int consonantCount = 0;
        int notLetterCount = 0;

        for(char c: input.toCharArray()) {
            if("aeiou".indexOf(c) != -1) {
                vowelCount++;
            } else if(Character.isLetter(c)) {
                consonantCount++;
            } else {
                notLetterCount++;
            }
        }

        System.out.println("Total vowels: " + vowelCount);
        System.out.println("Total consonants: " + consonantCount);
        System.out.println("Total not letters: " + notLetterCount);
    }
}

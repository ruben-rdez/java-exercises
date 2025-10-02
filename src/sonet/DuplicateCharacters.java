package sonet;

public class DuplicateCharacters {
    public static void main(String[] args) {
        String input = "hello";
        StringBuilder result = new StringBuilder();

        for (char c : input.toCharArray()) {
            result.append(c).append(c);
        }

        System.out.println("Original string: " + input);
        System.out.println("String with duplicated characters: " + result.toString());
    }
}

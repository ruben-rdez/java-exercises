package hackerrank;

public class ReverseString {
    public static void main(String[] args) {
        String strString = "asmr for sleeping";
        StringBuilder stringBuilder = new StringBuilder(strString);
        String strReversed = stringBuilder.reverse().toString();
        System.out.println("Reversed String: " + strReversed);
    }
}

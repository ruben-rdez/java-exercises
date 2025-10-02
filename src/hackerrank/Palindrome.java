package hackerrank;

public class Palindrome {
    public static void main(String[] args) {
        String strString = "no melon";
        strString = strString.replaceAll("","");
        StringBuilder stringBuilder = new StringBuilder(strString);
        String reversedString = stringBuilder.reverse().toString();
        boolean palindrome = strString.equals(reversedString);
        System.out.println("Is the string a palindrome? " + palindrome);
    }


}

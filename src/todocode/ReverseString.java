package todocode;

public class ReverseString {
    public static void main(String[] args) {
        //Dado un String, devuelve el mismo string con los caracteres en orden inverso
        String input = "Suki";
        String reversed = reverseString(input);
        System.out.println("Original: " + input);
        System.out.println("Reversed: " + reversed);
    }

    public static String reverseString(String input){
        StringBuilder stringBuilder = new StringBuilder(input);
        return stringBuilder.reverse().toString();
    }
}

package todocode;

public class EmptyBlank {
    public static void main(String[] args) {
        System.out.println("".isEmpty());
        System.out.println(" ".isEmpty());
        System.out.println("\n".isEmpty());

        System.out.println("".isBlank());
        System.out.println(" ".isBlank());
        System.out.println("\n".isBlank());

        String str1 = new String("Suki");
        String str2 = new String("suki");

        System.out.println(str1 == str2);
        System.out.println(str1.equalsIgnoreCase(str2));

    }
}

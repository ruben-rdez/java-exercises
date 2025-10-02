package excercises;

public class Palin {
    public static void main(String[] args) {
        String str = "madam";
        StringBuilder stringBuilder = new StringBuilder(str).reverse();
        System.out.println(str.contentEquals(stringBuilder));
    }
}

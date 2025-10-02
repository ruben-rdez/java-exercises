package excercises;

public class Reverse {
    public static void main(String[] args) {
        String str = "Verification";
        StringBuilder stringBuilder = new StringBuilder(str).reverse();
        System.out.println(stringBuilder.toString());
    }
}

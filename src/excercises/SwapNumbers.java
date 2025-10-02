package excercises;

public class SwapNumbers {
    public static void main(String[] args) {
        int a = 3, b = 21;
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("a: " + a + ", b: " + b);
    }
}

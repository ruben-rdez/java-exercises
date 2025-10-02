package todocode;

public class Count {
    private static int count = 5;
    private int value;

    public Count() {
        value = ++count;
        System.out.println("Counter created with value: " + value);
    }

    public static void showCount() {
        System.out.println("Static count: " + count);
    }

    public static void main(String[] args) {
        Count.showCount();
        Count c1 = new Count();
        Count c2 = new Count();
        Count.showCount();
        System.out.println("Final static count: " + count);
    }
}
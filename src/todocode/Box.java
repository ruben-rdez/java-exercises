package todocode;

class Box {
    int value;

    Box(int value) {
        this.value = value;
    }

    static void modify(Box b, int newValue) {
        b.value = newValue;         // Línea A
        b = new Box(999);           // Línea B
    }

    public static void main(String[] args) {
        Box myBox = new Box(10);    // myBox.value = 10
        modify(myBox, 42);
        System.out.println("Box value after modify: " + myBox.value);
    }
}

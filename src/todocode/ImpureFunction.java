package todocode;

public class ImpureFunction {

    private static int counter = 0;

    // Impure: modifies external state (side effect)
    public static int increment(int value) {
        counter += value;   // modifies global variable
        return counter;
    }

    // Impure: depends on system state (non-deterministic)
    public static long getCurrentTime() {
        return System.currentTimeMillis();
    }

}

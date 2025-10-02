package todocode;

import java.util.ArrayList;
import java.util.List;

public class PureFunction {

    // Pure function: only depends on inputs, no external side effects
    public static int add(int a, int b){
        return a + b;
    }

    // Pure function: works only with the given list, doesn’t mutate it
    public static List<Integer> doubleElements(List<Integer> numbers) {
        List<Integer> result = new ArrayList<>();
        for (Integer num : numbers) {
            result.add(num * 2);
        }
        return result; // returns a new list, original unchanged
    }

    public static void main(String[] args) {
        System.out.println(add(2, 3)); // always 5
        System.out.println(add(2, 3)); // always 5 again
    }
}

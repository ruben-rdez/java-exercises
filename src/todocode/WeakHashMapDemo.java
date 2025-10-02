package todocode;

import java.util.Map;
import java.util.WeakHashMap;

public class WeakHashMapDemo {
    public static void main(String[] args) {
        Map<Object, String> weakMap = new WeakHashMap<>();
        Object key1 = new Object();
        Object key2 = new Object();

        weakMap.put(key1, "Value 1");
        weakMap.put(key2, "Value 2");

        System.out.println("Before GC: " + weakMap.values());

        // Remove strong reference to key1
        key1 = null;

        System.gc();

        // Give GC some time
        try {
            Thread.sleep(100);
        } catch (InterruptedException ignored) {}

        System.out.println("After GC: " + weakMap.values());
    }
}

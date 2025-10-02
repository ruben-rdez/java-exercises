package hackerrank;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCacheImplementation {

    private final int capacity;
    private final LinkedHashMap<Integer, Integer> cache;

    public LRUCacheImplementation(int capacity) {
        this.capacity = capacity;
        this.cache = new LinkedHashMap<>(capacity, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
                return size() > capacity;
            }
        };
    }

    public int get(int key) {
        return cache.getOrDefault(key, -1);
    }

    public void put(int key, int value) {
        cache.put(key, value);
    }

    public static void main(String[] args) {
        LRUCacheImplementation lru = new LRUCacheImplementation(2);
        lru.put(1, 10);
        lru.put(2, 20);
        System.out.println(lru.get(1)); // 10
        lru.put(3, 30); // Removes key 2
        System.out.println(lru.get(2)); // -1 (not found)
    }
}

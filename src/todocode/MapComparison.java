package todocode;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapComparison {
    public static void main(String[] args) {
        // HashMap - no order guarantee
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Zebra", 1);
        hashMap.put("Apple", 2);
        hashMap.put("Banana", 3);
        System.out.println("HashMap: " + hashMap); // Random order

        // LinkedHashMap - insertion order
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("Zebra", 1);
        linkedHashMap.put("Apple", 2);
        linkedHashMap.put("Banana", 3);
        System.out.println("LinkedHashMap: " + linkedHashMap); // Insertion order

        // TreeMap - sorted order
        Map<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("Zebra", 1);
        treeMap.put("Apple", 2);
        treeMap.put("Banana", 3);
        System.out.println("TreeMap: " + treeMap); // Sorted order: Apple, Banana, Zebra
    }
}
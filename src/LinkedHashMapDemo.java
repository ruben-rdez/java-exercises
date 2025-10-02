import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

public class LinkedHashMapDemo {
    public static void main(String[] args){
        // Create a LinkedHashMap with access order set to true
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>(16, 0.75f, true);
        linkedHashMap.put("One", 1);
        linkedHashMap.put("Two", 2);
        linkedHashMap.put("Three", 3);
        linkedHashMap.put("Four", 4);

        System.out.println("LinkedHashMap elements in insertion order:");
        printMap(linkedHashMap);

        // Access an element to change the access order
        System.out.println("\nAccessing an element to change access order: "+linkedHashMap.get("Two"));

        //Print the elements again to show access order
        System.out.println("\nLinkedHashMap elements after accessing an element (access order):");
        printMap(linkedHashMap);

        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Sukis");
        linkedList.add("Tutsis");
        linkedList.add("Lokis");
        System.out.println(linkedList.get(1));
    }

    private static void printMap(Map<String, Integer> linkedHashMap) {
        for(Map.Entry<String, Integer> entry : linkedHashMap.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}

package todocode;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class DuplicateCount {
    public static void main(String[] args) {
        int[] array = {1,1,2,3,3,3,4,4,5,6,6,6,7,8,9};

        Map<Integer, Integer> result = new LinkedHashMap<>();
        for(int num: array){
            result.put(num, result.getOrDefault(num, 0) + 1);
        }
        System.out.println(result);
    }
}

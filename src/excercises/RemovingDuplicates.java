package excercises;

import java.util.HashSet;

public class RemovingDuplicates {
    public static void main(String[] args) {
        int[] array = {1,2,2,3,4,4};
        HashSet<Integer> set = new HashSet<>();
        for(int num: array){
            set.add(num);
        }
        System.out.println(set);
    }
}

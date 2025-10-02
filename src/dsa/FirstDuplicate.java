package dsa;

import java.util.HashSet;

public class FirstDuplicate {
    public static void main(String[] args) {
        int[] nums = {2, 1, 3, 5, 3, 2};
        System.out.println(firstDuplicate(nums));
    }

    private static int firstDuplicate(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();
        for(int num: nums){
            if(seen.contains(num)){
                return num;
            }
            seen.add(num);
        }
        return -1;
    }
}

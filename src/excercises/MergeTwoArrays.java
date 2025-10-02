package excercises;

import java.util.Arrays;

public class MergeTwoArrays {
    public static void main(String[] args) {
        int[] array1 = {1,3,5};
        int[] array2 = {2,4,6};
        int[] merged = new int[array1.length + array2.length];
        System.arraycopy(array1,0,merged,0,array1.length);
        System.arraycopy(array2,0,merged,array1.length,array2.length);
        Arrays.sort(merged);
        System.out.println(Arrays.toString(merged));
    }
}

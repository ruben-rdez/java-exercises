package dsa;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ReverseArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        List<Integer> reversedArray = reverse(arr);
        System.out.println(reversedArray);
        
        reverseArray(arr);
        System.out.println(Arrays.toString(arr));
    }

    public static void reverseArray(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static List<Integer> reverse(int[] array){
        return Arrays.stream(array)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .toList();
    }
}

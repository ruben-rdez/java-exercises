import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.IntStream;

public class Testing2 {
    public static void main(String[] args) {
        int[] array1 = {1, 3, 5, 6, 7, 201};
        int[] array2 = {3, 5, 6, 99};

        int[] array3 = concatSortArrays(array1, array2);
        System.out.println("V1 : " + Arrays.toString(array3));

        int array4[] = concatSortArraysV2(array1, array2);
        System.out.println("V2 : " + Arrays.toString(array4));
    }

    public static int[] concatSortArrays(int[] array1, int[] array2){
        return IntStream.concat(Arrays.stream(array1), Arrays.stream(array2))
                .distinct()
                .sorted()
                .toArray();
    }

    public static int[] concatSortArraysV2(int[] array1, int[] array2){
        int length1 = array1.length;
        int length2 = array2.length;
        int[] array3 = new int[length1 + length2];
        Set<Integer> setUnique = new HashSet<>();

        for(int i=0; i<length1; i++){
            array3[i] = array1[i];
        }

        for(int j=0; j<length2; j++){
            array3[length1 + j] = array2[j];
        }

        for (int num : array3) {
            setUnique.add(num);
        }

        return setUnique.stream().mapToInt(Integer::intValue).sorted().toArray();
    }
}

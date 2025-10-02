import java.util.*;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Testing {
    public static void main(String[] args){
        int[] array1 = {1, 3, 5, 6, 7, 201};
        int[] array2 = {3, 5, 6, 99};
        Integer[] array3 = mergeUnique(array1, array2);
        Integer[] array7 = mergeArray(array1, array2);
        System.out.println(Arrays.toString(array3));
        System.out.println(Arrays.toString(array7));

        List<Integer> fusion = Stream.concat(Arrays.stream(array3), Arrays.stream(array7))
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println(fusion);
    }

    private static Integer[] mergeUnique(int[] array1, int[] array2) {
        int length1 = array1.length;
        int length2 = array2.length;
        int[] result = new int[length1 + length2];
        Set<Integer> unique = new HashSet<>();

        for(int i=0; i<length1; i++){
            result[i] = array1[i];
        }

        for(int j=0; j<length2; j++){
            result[length1 + j] = array2[j];
        }

        for(int k =0;k<result.length;k++){
            int number = result[k];
            if(!unique.contains(number)){
                unique.add(number);
            }
        }
        Integer[] resultado = unique.toArray(new Integer[0]);
        //int[] resultadito = unique.stream().mapToInt(Integer::intValue).toArray();
        Arrays.sort(resultado);
        return resultado;
    }

    private static Integer[] mergeArray(int[] array1, int[] array2) {
        int[] array4 = IntStream.concat(Arrays.stream(array1), Arrays.stream(array2))
                .distinct()
                .sorted()
                .toArray();
        return  Arrays.stream(array4).boxed().toArray(Integer[]::new);
    }
}


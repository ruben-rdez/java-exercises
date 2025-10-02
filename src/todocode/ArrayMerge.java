package todocode;

import java.util.*;
import java.util.stream.IntStream;

public class ArrayMerge {
    public static void main(String[] args) {
        int[] a = {5, 3, 9, 1, 3};
        int[] b = {4, 9, 2, 8, 5};

        int[] c = IntStream.concat(Arrays.stream(a), Arrays.stream(b))
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .mapToInt(Integer::intValue)
                .toArray();

        System.out.println(Arrays.toString(c));

        List<Integer> combined = new ArrayList<>();
        for(int num: a){
            combined.add(num);
        }

        for(int num: b){
            combined.add(num);
        }

        Set<Integer> unique = new HashSet<Integer>(combined);
        Integer[] arrayResult = unique.toArray(new Integer[0]);
        Arrays.sort(arrayResult, Collections.reverseOrder());
        int[] arrayResultInt = Arrays.stream(arrayResult)
                .mapToInt(Integer::intValue)
                .toArray();

//        List<Integer> result = new ArrayList<Integer>(unique);
//        Collections.sort(result, Collections.reverseOrder());
//
//        int[] arrayResult = new int[result.size()];
//        for(int i = 0; i < result.size(); i++){
//            arrayResult[i] = result.get(i);
//        }

        System.out.println(Arrays.toString(arrayResultInt));
    }
}

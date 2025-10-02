import java.util.Arrays;
import java.util.stream.Stream;

public class RemoveDuplicates {
    public static void main(String[] args){
        int[] nums = {1,1,2,3,4,4,5,5};
        Integer[] noDuplicates = Arrays.stream(nums).boxed().distinct().toArray(Integer[]::new);
        int[] array = Stream.of(noDuplicates).mapToInt(Integer::intValue).toArray();
        System.out.println(Arrays.toString(array));
    }
}

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

public class ArrayExample {
    public static void main(String[] args) {
        int[] data = {1,2,3,4,5,6,7,8,9,10};

        Integer[] arr1 = Arrays.stream(data).boxed().toArray(Integer[]::new);
        Integer[] arr2 = IntStream.of(data).boxed().toArray(Integer[]::new);

        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));

        List<Integer> list1 = Arrays.stream(data).boxed().toList();
        List<Integer> list2 = IntStream.of(data).boxed().sorted(Comparator.reverseOrder()).toList();

        System.out.println(list1);
        System.out.println(list2);

        Integer[] numbers = list2.toArray(new Integer[0]);
        int[] arrNumbers = list1.stream().mapToInt(Integer::intValue).toArray();

        System.out.println(Arrays.toString(arrNumbers));

        List<String> names = Arrays.asList("Suki","Lokis", "Tutsis","Suncho");
        List<String> list = names.stream()
                .sorted(Comparator.comparingInt(String::length).reversed()).toList();
        System.out.println(list);

        int[] array1 = {1, 3, 5, 6, 7, 201};
        int[] array2 = {3, 5, 6, 99};

        int[] array3 = IntStream.concat(Arrays.stream(array1), Arrays.stream(array2))
                .boxed()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .mapToInt(Integer::intValue)
                .toArray();
        System.out.println(Arrays.toString(array3));

    }
}

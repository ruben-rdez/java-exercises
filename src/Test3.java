import java.util.List;

public class Test3 {
    public static void main(String[] args){
        List<Integer> numbers = List.of(6,7,8,9,0);
        int sum = numbers.stream().reduce(0, Integer::sum);
        int sum2 = numbers.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sum);

    }
}

import java.util.*;

public class CollectionsApp {
    public static void main(String[] args){
        List<String> names = Arrays.asList("Suki","Lokis","Tutsis");
        Collections.sort(names);
        System.out.println(names);
        names.stream().map(String::toUpperCase).forEach(System.out::println);

        Collections.reverse(names);
        System.out.println(names);

        List<Integer> numbers = Arrays.asList(1,3,6,9);
        Integer max = Collections.max(numbers);
        System.out.println(max);
        Collections.shuffle(numbers);
        System.out.println(numbers);
        int sum = numbers.stream().reduce(0, Integer::sum);

        List<String> emptyList = Collections.emptyList();
        List<String> noEmptyList = new ArrayList<>(emptyList);
        noEmptyList.add("Grape");
        noEmptyList.add("Apple");
        System.out.println(noEmptyList);

        Set<String> emptySet = Collections.emptySet();
        Set<String> noEmptySet = new HashSet<>(List.copyOf(emptySet));
        noEmptySet.add("Test");
        noEmptySet.add("Doe");
        System.out.println(noEmptySet);
    }
}

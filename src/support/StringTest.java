package support;

//import static java.lang.StringTemplate.STR;

import java.util.ArrayList;
import java.util.List;

public class StringTest {
    public static void main(String[] args) {
        String str = "Suki";
        String str2 = "Suki";
        String str3 = new String("Suki");

        System.out.println(str == str2);
        System.out.println(str == str3.intern());

//        String name = "Suki";
//        String greeting = STR."Hello, {name}!";
//        System.out.println(greeting);

        List<String> list1 = List.of("Suki", "Miki", "Taki");
        List<String> list2 = List.of("Suki", "Miki", "Taki");
        List<String> concatenated = new ArrayList<>(list1);
        concatenated.addAll(list2);
        System.out.println(concatenated);

        try(var executor = java.util.concurrent.Executors.newSingleThreadExecutor()) {
            executor.submit(() -> {
                System.out.println("Hello from a thread!");
            }).get();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package functional;

import java.util.function.Function;

public class Lambda {
    public static void main(String[] args){
        Messenger messenger = (message, age) -> {
            System.out.println("Hello from Lambda " + message);
            System.out.println("Suki Age: " + age);
        };
        messenger.sendMessage("and beyond", 88);

        Function<Integer, String> function = String::valueOf;
        String result = function.apply(34);
        System.out.println(result);
    }
}

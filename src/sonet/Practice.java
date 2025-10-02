package sonet;

import java.util.List;

public class Practice {
    public static void main(String[] args){
        var isValid = true;
        var number1 = 80;

        var numbers = List.of(1,2,3,4,5,6,7,8,9,10);
        numbers.forEach( n -> {
            if(n % 2 == 0) {
                System.out.println(n);
            }
        });

        var person1 = new Person("Alice", 30);
        System.out.println(person1.name());
    }

    record Person(String name, int age){}
}

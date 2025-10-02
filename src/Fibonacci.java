import java.util.ArrayList;
import java.util.List;

public class Fibonacci {
    public static void main(String[] args){
        int top = 20;
        int firstNumber = 0;
        int secondNumber = 1;
        int nextNumber = 1;
        List<Integer> fibo = new ArrayList<>();

        for(int i = 0; i < top; i++){
            fibo.add(firstNumber);
            firstNumber = secondNumber;
            secondNumber = nextNumber;
            nextNumber = firstNumber + secondNumber;
        }
        System.out.println(fibo);
    }
}

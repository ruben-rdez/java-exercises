package todocode;

public class Fibonacci {
    public static void main(String[] args) {
        //Implementa una función que retorne el n-ésimo número de la secuencia de Fibonacci

        System.out.println(fibonacci(10)); // Debería imprimir 55
    }

    public static int fibonacci(int num){
        if(num <= 1) return num;

        int first = 0;
        int second = 1;
        for(int i = 2; i <= num; i++){
            int next = first + second;
            first = second;
            second = next;
        }
        return second;
    }
}

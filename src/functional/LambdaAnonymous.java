package functional;

public class LambdaAnonymous {
    public static void main(String[] args){

        // Anonymous class
        Operador op = new Operador(){
            @Override
            public int operar(int num1, int num2){
                return num1 + num2;
            }
        };
        System.out.println("With Anonymous class: " + op.operar(3, 2));

        // Lambda
        Operador op2 = (int num1, int num2) -> num1 + num2;
        System.out.println("With lambda: " + op2.operar(3, 2));

        // Method reference
        Operador op3 = Integer::sum;
        System.out.println("With method reference: " + op3.operar(3, 2));

    }
}

package todocode;

public class ReverseInteger {
    public static void main(String[] args) {
        //Invierte los dígitos de un número entero. Considera los valores negativos
        //y posibles desbordamientos de 32 bits.

//        System.out.println(reverse(123));        // 321
//        System.out.println(reverse(-456));       // -654
//        System.out.println(reverse(1200));       // 21
//        System.out.println(reverse(1534236469));

        int[] arr = {10, 20, 30, 40, 50};

        System.out.println("Original Array");
        printArray(arr);

        reverseArrayInteger(arr);

        System.out.println("Reversed Array");
        printArray(arr);
    }

    public static int reverse(int num){
        int reversed = 0;

        while(num != 0){
            int digit = num % 10;
            num = num / 10;

            if (reversed > Integer.MAX_VALUE/10 || (reversed == Integer.MAX_VALUE/10 && digit > 7))
                return 0;
            if (reversed < Integer.MIN_VALUE/10 || (reversed == Integer.MIN_VALUE/10 && digit < -8))
                return 0;

            reversed = reversed * 10 + digit;
        }
        return reversed;
    }

    public static void reverseArrayInteger(int[] arr){
        int start = 0;
        int end = arr.length - 1;

        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }
    }

    public static void printArray(int[] arr){
        for(int num: arr){
            System.out.println(num);
        }
        System.out.print("\n");
    }
}

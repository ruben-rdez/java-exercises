package excercises;

public class NumberIsArmstrong {
    public static void main(String[] args) {
        int num = 153, temp = num;
        double sum = 0;
        while(temp!=0){
            int digit = temp % 10;
            sum = sum + Math.pow(digit, 3);
            temp = temp/10;
        }
        System.out.println(num == sum);
    }
}

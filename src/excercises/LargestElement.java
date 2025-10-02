package excercises;

public class LargestElement {
    public static void main(String[] args) {
        int[] array = {1,3,5,7,9};
        int largest = array[0];
        for(int num: array){
            if(num > largest){
                largest = num;
            }
        }
        System.out.println(largest);
    }
}

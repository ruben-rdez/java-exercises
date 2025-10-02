import java.util.Arrays;

public class MaximumProductOfThreeNumbers {
    public static void main(String[] args){
        int[] nums = {1,2,3,4};
        Arrays.sort(nums);
        int length = nums.length;
        int a = nums[0];
        int b = nums[1];

        int x = nums[length - 3];
        int y = nums[length - 2];
        int z = nums[length - 1];
        int aws = a*b*z;
        int aws1 = x*y*z;
        int finalResult = Math.max(aws, aws1);
        System.out.println(finalResult);
    }
}

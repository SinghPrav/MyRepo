package Prepration.codepractise.array;

public class consecutiveones {
    public static void main(String[] args) {
       int [] nums = {1,1,0,1,1,1};
        System.out.println("cpont>>>>"+findMaxConsecutiveOnes(nums));
    }
    public static int findMaxConsecutiveOnes(int[] nums) {
        int c = 0;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                c++;
            } else {
                max = Math.max(c, max);
                c = 0;
            }
        }
        return Math.max(c, max);
    }
}

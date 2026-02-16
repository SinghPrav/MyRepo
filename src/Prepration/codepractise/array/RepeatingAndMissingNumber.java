package Prepration.codepractise.array;
// Find the repeating and missing number in an array of n elements
// which contains numbers from 1 to n. One number is missing and one number is repeated.
public class RepeatingAndMissingNumber {
    public static void main(String[] args) {
        int[] nums = {3,1,2,5,3};
        int[] res = getMissingAndRepeating(nums);
        System.out.println("Missing num: "+ res[0]+ " Repeating num: "+ res[1]);
    }

    private static int[] getMissingAndRepeating(int[] nums) {
            int[] res = new int[2];
            int n = nums.length;
            int sn = n * (n + 1) / 2;
             int sn2 = n * (n + 1) * (2 * n + 1) / 6;
             int s = 0, s2 = 0;
             for (int i = 0; i < n; i++) {
                 s += nums[i];
                 s2 += nums[i] * nums[i];
             }
             int val1 = sn - s;
             int val2 = sn2 - s2;
             res[0] = (val1 + val2 / val1) / 2;
             res[1] = res[0] - val1;
             return res;
    }
}

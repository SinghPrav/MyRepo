package Prepration.codepractise.array;
// Get the minimum length of subarray whose sum is greater than or equal to target
public class TargetWithMinSubarraySum {

    public static void main(String[] args) {
        int [] numbers = {2,3,1,2,4,3};
        int target = 7;
        int  a = minSubArrayLen(target, numbers);
        System.out.println("Target  minSubArrayLen index: "+ a);
    }
    public static int minSubArrayLen(int target, int[] nums) {
        int i=0;
        int j = nums.length;
        int sum = 0;
        int minLength = Integer.MAX_VALUE;
        for(int d=0; d< j; d++){
            sum += nums[d];
            while(sum >= target){
                minLength = Math.min(minLength, d + 1 - i);
                sum -= nums[i++];
            }
        }
        return (minLength != Integer.MAX_VALUE ? minLength : 0);
    }
}

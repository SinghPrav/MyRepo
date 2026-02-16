package Prepration.codepractise.array;
// Given an array of integers that is already sorted in ascending order,
// find two numbers such that they add up to a specific target number.
public class TwoSumWithTarget {
    public static void main(String[] args) {
        int [] numbers = {2,7,11,15};
        int target = 9;
        int [] a = twoSum(numbers, target);
        System.out.println("Target index: "+ a[0] + ","+a[1]);
    }
    public static int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                return new int[]{left + 1, right + 1};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[]{-1, -1};
    }
}

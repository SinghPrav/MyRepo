package Prepration.codepractise.array;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LeadersInArray {
    public static void main(String[] args) {
        LeadersInArray leadersInArray = new LeadersInArray();
        int nums[] = {1, 2, 5, 3, 1, 2};
        List<Integer> leaders = leadersInArray.leaders(nums);
        System.out.print("Leaders in the array: "+leaders);
    }
    public List<Integer> leaders(int[] nums) {
        List<Integer> result = new ArrayList<>();
        int maxFromRight = nums[nums.length-1];
        for (int i = nums.length - 1; i >= 0; i--) {
            if (nums[i] >= maxFromRight) {
                result.add(nums[i]);
                maxFromRight = nums[i];
            }
        }
        Collections.reverse(result);
        return result;
    }
}

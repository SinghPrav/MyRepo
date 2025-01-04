package Prepration.DSpattern.backtracking;

import java.util.*;

public class AllPermutation {
    /*
                             [1,2,3]
      0           1,2,3         2,1,3               3,2,1
      1        1,2,3  1,3,2    2,1,3  2,3,1     3,2,1   3,1,2
      2       1,2,3           2,1,3            3,2,1
     */


    public static void main(String[] args) {
        int [] a={1,2,3};
        List<List<Integer>> ans = permute(a);
        System.out.println(ans);
    }
    private static void recursionCompute(int index, int[] nums, List<List<Integer>> ans) {
        if(index == nums.length) { // 2       1,2,3           2,1,3            3,2,1
            List<Integer> finalPermu = new ArrayList<>();
            for (int i = 0; i < nums.length; i++) {
                finalPermu.add(nums[i]);
            }
            ans.add(finalPermu);
            return;
        }
        for (int j = index; j < nums.length; j++) {
            swapFun(index, j, nums);
            recursionCompute(index+1, nums, ans);
            swapFun(index, j, nums);
        }

    }

    private static void swapFun(int index, int j, int[] nums) {
        int t = nums[index];
        nums[index]= nums[j];
        nums[j]= t;
    }

    private static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        recursionCompute(0, nums, ans);
        return ans;
    }
}

package Prepration.codepractise.array;

import java.util.HashSet;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class RotateArray {
    public static void main(String[] args) {
        int nums[] = {1,2,3,4,5,6,7};
        int k = 3;

        nums = rotateArrWithExtraSpace(nums, k);
        for (int i = 0; i < nums.length; i++) {
            System.out.println("Num :--->"+ nums[i]);
        }
       int  numsNew [] = {1,2,3,4,5,6,7};
         rotateArr(numsNew, k);
    }

    public static void rotateArr(int[] nums, int k) {
        k = k % nums.length;
        int count=0;

        for( int j=0; count< nums.length ;j++){
            int current = j;
            int prev = nums[j];
            do{
                int next = (current + k) %nums.length;
                int temp = nums[next];
                nums[next] = prev;
                prev = temp;
                current = next;
                count ++;
            }while(j != current);
        }

        for (int i = 0; i < nums.length; i++) {
            System.out.println("Num new :--->"+ nums[i]);
        }
    }

    private static int[] rotateArrWithExtraSpace(int[] nums, int step) {
        int n = nums.length;
        step = step % n;
        int [] rotation = new int[n];

        for (int i = 0; i < n; i++) {
            rotation[(i+step)%n] = nums[i];
        }
        for (int i = 0; i < n; i++) {
            nums[i] = rotation[i];
        }
        return nums;
    }
}


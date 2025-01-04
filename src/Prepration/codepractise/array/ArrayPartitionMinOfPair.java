package Prepration.codepractise.array;


import static java.util.Arrays.sort;

public class ArrayPartitionMinOfPair {

    public static void main(String[] args) {
        int nums[] = {6,2,6,5,1,2};
        System.out.println("Min Pair sum:--->"+arrayPairSum(nums));
    }
    public static int arrayPairSum(int[] nums) {
        int i=0;
        int j= nums.length-1;
        sort(nums);
        int sum=0;
        while(i<j){
            sum+=nums[i];
            i+=2;
        }


        return sum;
    }
}

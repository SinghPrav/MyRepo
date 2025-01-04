package Prepration.codepractise.array;

public class TwoSumWithTarget {
    public static void main(String[] args) {
        int [] numbers = {2,7,11,15};
        int target = 9;
        int [] a = twoSum(numbers, target);
        System.out.println("Target index: "+ a[0] + ","+a[1]);
    }
    public static int[] twoSum(int[] numbers, int target) {
        int low = 0;
        int high = numbers.length-1;
        int a[] = new int[2];
        a[0]= -1;
        a[1]=-1;
        while(low< high){
            int sum = numbers[high]+numbers[low];
            if(sum ==target){
                a[0]= low+1;
                a[1] =high+1;
                return a;
            }else if(sum < target){
                ++ low;
            }else
            {
                --high;
            }
        }
        return a;
    }
}

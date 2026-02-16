package Prepration.codepractise.array;
// Find the index of largest number which is at least twice of all other numbers
public class twiceBigOrTowlargest {
    public static void main(String[] args) {
       // int[] nums = {3,6,1,0};
        int[] nums = {2,3,1,0,4,5};
        System.out.println("Twice number available: "+ dominantIndex1(nums));
    }
    public static int dominantIndex(int[] nums) {
        if (nums == null || nums.length == 0) return -1;
        int max = -1, secondMax = -1, index = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max) {
                secondMax = max;
                max = nums[i];
                index = i;
            } else if (nums[i] > secondMax) {
                secondMax = nums[i];
            }
        }
        return max >= 2 * secondMax ? index : -1;
    }
    public static int dominantIndex1(int[] nums) {

        int index = -1;
        int max = -1, max1= -1;

        for(int i=0;i< nums.length;i++){

            if(nums[i] > max1){
                int temp;
                temp = max1;
                max1 = nums[i];
                max = temp;
                index = i;
            }else if(nums[i] > max ){
                max = nums[i];
            }
        }

        return max * 2<= max1 ? index : -1;
    }
}

package Prepration.codepractise.array;

public class twiceBigOrTowlargest {
    public static void main(String[] args) {
        int[] nums = {3,6,1,0};
        System.out.println("Twice number available: "+ dominantIndex(nums));
    }
    public static int dominantIndex(int[] nums) {

        int index = -1;
        int max = -1, max1= -1;

        for(int i=0;i< nums.length;i++){

            if(nums[i] > max1){
                int temp;
                temp = max1;
                max1 = nums[i];
                max = temp;
                index = i;
            }else if(max < nums[i] ){
                max = nums[i];
            }
        }

        return max * 2<= max1 ? index : -1;
    }
}

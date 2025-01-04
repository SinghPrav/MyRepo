package Prepration.codepractise.array;

public class pivot {
    public static void main(String[] args) {
        //Explaine Index is pivot when both side have equal some
       int[] nums = {1,7,3,6,5,6};
        System.out.println("Final pivot: "+ getPivot(nums));
    }
    public static int pivotIndex(int[] nums) {
        int i=0,first = nums[0], size = nums.length, last=0;
        last = nums[size-1];
        i=  i+1;
        size= size-2;

        while(i <= size){

            if(first == last ){

                return i;
            }else if(first < last){
                first += nums[i];

                i++;
            }else{
                last += nums[size];

                size --;
            }

        }
        if(last == 0 && i==1){
            return 0;
        }
        return -1;
    }
    public  static  int getPivot(int nums[]){
        int sum = 0, left=0;
        int length = nums.length;
        for(int i=0;i<length;i++){
            sum+=nums[i];
        }
        System.out.println("Sum: "+sum);
        for(int i = 0; i < length; i++) {
            if(i!=0){
                left += nums[i-1];
            }
            if(sum-nums[i] == 2*left){
                return i;
            }

        }
        return -1;
    }
}

package Prepration.codepractise.array;

/**
 * Given an array arr[] of non-negative numbers.
 * Each number tells you the maximum number of steps you can jump forward from that position.
 * For example:
 * If arr[i] = 3, you can jump to index i + 1, i + 2, or i + 3 from position i.
 * If arr[i] = 0, you cannot jump forward from that position.
 * Your task is to find the minimum number of jumps needed to move from
 * the first position in the array to the last position.
 * Note: Print -1 if you can't reach the end of the array.
 */
public class MinJump {
    // Driver method to test the above function
    public static void main(String[] args)
    {
        //int arr[] = new int[] { 1, 3, 5, 8, 9, 2, 6, 7, 6, 8, 9 };
       // int arr[] = new int[] { 9 ,10 ,1 ,2, 3, 4, 8, 0, 0 ,0 ,0, 0 ,0, 0 ,1};
      //  int arr[] = new int[] { 1 ,2 ,3 ,1, 1, 0, 2, 5};
        int arr[] = new int[] { 1 ,2 ,4 ,1, 1, 0, 2, 5};

        // calling minJumps method
        System.out.println(minJumps(arr));
    }
    static int minJumps(int arr[])
    {
        if (arr.length <= 1)
            return 0;

        //If value of first index guarantees
        //only 1 jump is needed, return 1
        if (arr[0] >= arr.length-1)
            return 1;

        // Return -1 if not possible to jump
        if (arr[0] == 0)
            return -1;

        // initialization
        int maxReach = arr[0];
        int step = arr[0];
        int jump = 1;

        // Start traversing array
        for (int i = 1; i < arr.length; i++) {
            // Check if we have reached
// the end of the array
            if (i == arr.length - 1)
                return jump;

            //Check if value at current index guarantees jump to end
            if (arr[i] >= (arr.length-1) - i)
                return jump + 1;

            // updating maxReach
            maxReach = Math.max(maxReach, i + arr[i]);

            // we use a step to get to the current index
            step--;

            // If no further steps left
            if (step == 0) {
                // we must have used a jump
                jump++;

                // Check if the current
// index/position or lesser index
                // is the maximum reach point
// from the previous indexes
                if (i >= maxReach)
                    return -1;

                // re-initialize the steps to the amount
                // of steps to reach maxReach from position i.
                step = maxReach - i;
            }
        }

        return -1;
    }
}

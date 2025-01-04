package Prepration.codepractise.sliding;

public class ChocklateDistribute {
    /*
    Divide varaiable among k so that min diff
    arr = [3, 4, 1, 9, 56, 7, 9, 12], m = 5
    array of packets and packet can have any number of chocolate but we need distribute exactly one packet
    * */

    public static void main(String[] args) {

        int arr[] = {3, 4, 1, 9, 56, 7, 9, 12};
        int k = 5;
        //Find min of Max and Min of all distribution
        java.util.Arrays.sort(arr);
        //{1, 3, 4, 7, 9, 9, 7, 12, 56};
        int n = arr.length;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i <n-k+1; i++) {
            int first = arr[i];
            int last = arr[i+k-1];
            int diff = last - first;
            min = Math.min(min, diff);
        }
        System.out.println("Min value: "+min);
    }
}

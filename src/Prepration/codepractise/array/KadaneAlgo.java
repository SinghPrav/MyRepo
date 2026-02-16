package Prepration.codepractise.array;
// Find the maximum sum of sub array using Kadane's algorithm
public class KadaneAlgo {
    public static void main(String[] args) {

        int a[] = {2, 3, -8, 7, -1, 2, 3};
        getMaxSubArraySumBrut(a);
        getMaxSubArraySum(a);
    }

    private static void getMaxSubArraySumBrut(int a[]){
        int res = a[0];
        int curr;
        for (int i = 0; i < a.length; i++) {
            curr = 0;
            for (int j = i; j < a.length; j++) {
                curr += a[j];
            }
            res = Math.max(res, curr);
        }
        System.out.println("Result "+ res);
    }
    private static void getMaxSubArraySum(int a[]){
        int res = a[0];
        int maxEnd = a[0];
        for (int i = 1; i < a.length; i++) {
            maxEnd = Math.max(maxEnd+a[i], a[i]);
            res = Math.max(res, maxEnd);
        }
        System.out.println("Result "+ res);
    }
}

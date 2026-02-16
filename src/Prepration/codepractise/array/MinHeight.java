package Prepration.codepractise.array;


import static java.util.Arrays.sort;
/*Minimize the maximum difference between the heights
Given an array arr[] representing the heights of towers and a positive integer k,
we can modify each tower’s height exactly once by either adding k or subtracting k.
After these modifications, find the minimum possible difference between the tallest and the shortest tower.

Note: It is compulsory to increase or decrease the height by k for each tower.
After the operation, the resultant array should not contain any negative integers.
 */
public class MinHeight {
    public static void main(String[] args) {
        int k = 3;
     //   int arr[] = {1, 5, 8, 10};
        int arr[] = {3, 9, 12, 16, 20};
        minHeight(arr, k);
    }

    public static void minHeight(int a[], int k) {
        sort(a);
        int n = a.length;
        int res = a[n-1]-a[0];
        for (int i = 0; i < n; i++) {
            if(a[i]-k<0){
                continue;
            }
           int min = Math.min(a[0]+k, a[i]-k);
            int max = Math.max(a[i]+k, a[n-1]-k);
            res = Math.min(res, max-min);
        }
        System.out.println("Result: "+res);
    }
}

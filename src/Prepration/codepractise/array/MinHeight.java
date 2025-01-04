package Prepration.codepractise.array;


import static java.util.Arrays.sort;

public class MinHeight {
    public static void main(String[] args) {
        int k = 2;
        int arr[] = {1, 5, 8, 10};
        minHeight(arr, k);
    }

    public static void minHeight(int a[], int k) {
        sort(a);
        int n = a.length;
        int res = a[n-1]-a[0];
        for (int i = 1; i < n; i++) {
            if(a[i]-k<0){
                continue;
            }
           int min = Math.min(a[0]+k, a[i]-k);
            int max = Math.max(a[i-1]+k, a[n-1]-k);
            res = Math.min(res, max-min);
        }
        System.out.println("Result: "+res);
    }
}

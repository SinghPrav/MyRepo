package Prepration.codepractise.array;

public class MaxProductSubArray {
    //The subarray with maximum product is {6, -3, -10} with product = 6 * (-3) * (-10) = 180.
    public static void main(String[] args) {
        int a[] = {-2, 6, -3, -10, 0, 2};
        getMaxProductSubArray(a);
    }

    private static void getMaxProductSubArray(int a[]){
        int pref = 1;
        int suff = 1;
        int maxProd= 0;
        int n= a.length;
        for (int i = 0; i < n; i++) {
          if(pref== 0) pref=1;
          if(suff==0) suff= 1;
          pref = pref*a[i];
          suff= suff* a[n-i-1];
            maxProd= Math.max(maxProd, Math.max(pref, suff));
        }

        System.out.println("Max product Sub array:  "+maxProd);
    }
}

package Prepration.codepractise.sliding;

public class MinSwapKsizeTogether {
    /* Minimum swap requd in array so that element will be in contigous format
     * Element should be a[i]<=k like {*2, *1, 3*, 6, 5} k=3 all less than 2,1,3
     * */
    public static void main(String[] args) {
        int a[] = {2, 1, 5, 6, 3};
        int k = 3;
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            if (a[i] <= k) {
                count++;
            }
        }
        int bad = 0;
        for (int i = 0; i < count; i++) {
            if (a[i] > k) {
                bad++;
            }
        }
        int ans = bad;
        for (int i = 0, j = count; j < a.length; i++, j++) {
            if (a[i] > k) {
                bad--;
            }
            if (a[j] > k) {
                bad++;
            }
            ans = Math.min(ans, bad);
        }
        System.out.println("MIN swap: "+ans);
    }
}

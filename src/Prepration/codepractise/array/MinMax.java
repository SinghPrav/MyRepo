package Prepration.codepractise.array;

public class MinMax {
    public static void main(String[] args) {
        int a[] = {1,8 ,10 ,6 ,4 ,6 ,9 ,1};
        int MIN= Integer.MAX_VALUE;
        int MAX= Integer.MIN_VALUE;
        int k=2;
        for (int i = 0; i < a.length; i++) {
            if(MIN > a[i]) {
                MIN = a[i];
            }
            if(MAX < a[i]) {
                MAX = a[i];
            }
        }
        MIN = MIN+k;
        MAX = MAX-k;

    }
    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}

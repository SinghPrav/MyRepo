package Prepration.codepractise.array;

public class ReArrangeArrayAlternative {
    public static void main(String[] args) {
        negativePositiveArrange();
        System.out.println("--------------");
        reArrangeAlterNative();
    }

    static void negativePositiveArrange() {
        int[] a = {3, 1, -2, -5, 2, -4};
        int[]  res = new int[a.length];
        int pos = 0;
        int neg = 1;
        for (int i = 0; i < a.length; i++) {
            if (a[i] < 0) {
                res[neg] = a[i];
                neg+=2;
            }else {
                res[pos] = a[i];
                pos+=2;
            }
        }
        for (int i = 0; i < res.length; i++) {
            System.out.print(""+res[i]+ ",");
        }
    }

    static void reArrangeAlterNative() {
        int[] a = {1,2,3,4,5,6};
        int left = 0;
        int right = a.length -1;
        int[]  res = new int[a.length];
        int i=0;
        while(left<=right){
            if(i%2 == 0) {
                res[i] = a[right];
                i++;
                right --;

            } else {
                res[i] = a[left];
                i++;
                left ++;
            }
        }

        for (int j = 0; j < res.length; j++) {
            System.out.print(""+res[j]+ ",");
        }
    }
}

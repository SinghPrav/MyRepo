package Prepration.codepractise.array;

import java.util.HashMap;
import java.util.Map;

public class MaxSubArrayLengthZeroSum {
    public static void main(String[] args) {
        int a[] = {2, 3, -8, 7, -1, 2, 3};
    //    getMaxSubArraySumZero(a);
        subArrayExists(a);
    }
    private static void getMaxSubArraySumZero(int a[]){
       int sum = 0;
       int maxResult=0;
        Map<Integer, Integer> hashMap = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            sum+=a[i];
            if(sum == 0){
                maxResult = i+1;
            } else {
                if(hashMap.get(sum) != null) {
                    maxResult = Math.max(maxResult, i- hashMap.get(sum));
                }else {
                    hashMap.put(sum, i);
                }
            }

        }

        System.out.println("Max Sub array:  "+maxResult);
    }

    public static void subArrayExists(int arr[])
    {
        int res = 0;
        for (int i = 0; i < arr.length; i++) {
            int sum = arr[i];
            if (sum == 0)
                res = i+1;
            for (int j = i + 1; j < arr.length; j++) {
                sum += arr[j];
                if (sum == 0){
                    res = Math.max(res, j-i+1);
                }

            }
        }

        System.out.println("Max Sub array:  "+res);

    }
}

package Prepration.codepractise.array;


import java.util.ArrayList;
import java.util.List;
import java.util.*;

import static java.util.Arrays.stream;
public class TripletSumZeroAndTarget {
    public static void main(String[] args) {
       // performTripletSumZero();
        performTripletSumTarget();
    }

    private static void performTripletSumZero() {
     //   int a[] = {-2, -2, -2, -1, -1, -1, 0, 0, 0, 2, 2, 2, 2};
        //int a[] = {0, -1, 2, -3, 1};
        int a[] = {1, -2, 1, 0, 5};
        Arrays.sort(a);
        List<String> ans = new ArrayList<>();
        for (int i = 0; i < a.length; i++) {
            if (i > 0 && a[i] == a[i - 1]) {
                continue;
            }
            int j = i + 1;
            int k = a.length - 1;
            while (j < k) {
                int sum = a[i] + a[j] + a[k];
                if (sum < 0) {
                    j++;
                } else if (sum > 0) {
                    k--;
                } else {
                    ans.add(a[i] + "," + a[j] + "," + a[k] + "->" + sum);
                    j++;
                    k--;
                    while (a[j] == a[j - 1])
                        j++;
                    while (a[k] == a[k + 1])
                        k--;
                }
            }
        }
        for (int i = 0; i < ans.size(); i++) {
            System.out.println("Triplet:-> " + ans.get(i));
        }
    }

    private static void performTripletSumTarget() {
        int a[] = {84,24, 14, 97, 93, 92, 83};
        int target = 181;
        Arrays.sort(a);
        List<String> ans = new ArrayList<>();
        for (int i = 0; i < a.length-1; i++) {
            if (i > 0 && a[i] == a[i - 1]) {
                continue;
            }
            int j = i + 1;
            int k = a.length - 1;
            while (j < k) {
                int sum = a[i] + a[j] + a[k];
                if (sum < target) {
                    j++;
                } else if (sum > target) {
                    k--;
                } else {
                    ans.add(a[i] + "," + a[j] + "," + a[k] + "->" + sum);
                    j++;
                    k--;
                }
            }
        }

        for (int i = 0; i < ans.size(); i++) {
            System.out.println("Target Triplet:-> " + ans.get(i));
        }
    }
}

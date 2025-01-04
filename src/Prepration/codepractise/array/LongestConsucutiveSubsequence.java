package Prepration.codepractise.array;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class LongestConsucutiveSubsequence {
    // The consecutive numbers here are 1, 2, 3, 4, 5, 6. These 6 numbers form the longest consecutive subsquence.
    public static void main(String[] args) {
        int a[] = {2, 6, 1, 9, 4, 5, 3};
        largestWithSort(a);
        System.out.println("*************************");
        largest(a);
    }
    private static void largest(int a[]) {
        int n = a.length;
        if(n ==0 ) return ;
        int largest = 1;
        Set<Integer> setBucket = new HashSet<>();
        for (int i = 0; i < n; i++) {
            setBucket.add(a[i]);
        }
        for (int i = 0; i < a.length; i++) {
            if (!setBucket.contains(a[i] - 1)) {
                int count = 0;
                int current = a[i];
                // Count consecutive numbers
                while (setBucket.contains(current)) {
                    count++;
                    current++;
                }
                largest = Math.max(largest, count);
            }
        }
        System.out.println("Largest: " + largest);
    }

    private static void largestWithSort(int a[]) {
        int lastSmallest = Integer.MIN_VALUE;
        int count = 0;
        int largest = 1;
        Arrays.sort(a);
        for (int i = 0; i < a.length; i++) {
            if (a[i] - 1 == lastSmallest) {
                count = count + 1;
                lastSmallest = a[i];
            } else if (a[i] != lastSmallest) {
                count = 1;
                lastSmallest = a[i];
            }
            largest = Math.max(largest, count);
        }
        System.out.println("Largest: " + largest);
    }
}

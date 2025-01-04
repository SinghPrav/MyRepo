package Prepration.codepractise.array;

import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.Collectors;

public class MoreThanNByKOccurence {
    //In the given array, 3 and 2 are the only elements that appears more than n/k times.
    public static void main(String[] args) {
        int a[] = {3, 1, 2, 2, 1, 2, 3, 3};
        int n = a.length;
        int k = 4;
        int count = countOccurrences(a, n, k);
        System.out.println(" Count: " + count);
    }

    public static int countOccurrences(int[] arr, int n, int k) {
        if (k < 2) return 0; // If k is less than 2, no element can appear more than n/k times

        int threshold = n / k;
        Map<Integer, Integer> frequencyMap = new HashMap<>();

        // Count the frequency of each element
        for (int num : arr) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        int count = 0;
        // Check which elements appear more than n/k times
        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() > threshold) {
                count++;
            }
        }

        return count;
    }
}

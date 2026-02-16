package Prepration.codepractise.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static java.util.Arrays.sort;

public class MergeInterval {
    public static void main(String[] args) {
        int[][] arr = {{1, 3}, {2, 4}, {6, 8}, {9, 10}};
       // int[][] arr = {{7, 8}, {1, 5}, {2, 4}};
        //List<int[]> res = mergeOverlap(arr);
        List<int[]> res = mergeOverlapIndex(arr);
        for (int[] interval : res){
            System.out.println(interval[0] + " " + interval[1]);
        }

    }

    public static List<int[]> mergeOverlapIndex(int[][] arr) {
        sort(arr, (a, b) -> Integer.compare(a[0], b[0]));
        for (int[] interval : arr){
            System.out.println("Sorted->"+interval[0] + " " + interval[1]);
        }
        int resIdx = 0;
        int[] curt = arr[0];
        System.out.println("curt->"+ Arrays.toString(curt));
        for (int i = 1; i < arr.length; i++) {

            // If current interval overlaps with the
            // last merged interval
            if (arr[resIdx][1] >= arr[i][0])
                arr[resIdx][1] = Math.max(arr[resIdx][1], arr[i][1]);

                // Move to the next interval
            else {
                resIdx++;
                arr[resIdx] = arr[i];
            }
        }
        List<int[]> out = new ArrayList<>();
        for (int i = 0; i < resIdx + 1; i++) {
            int[] time = {arr[i][0],arr[i][1]};
            out.add(time);
        }
        return out;
    }

    public static List<int[]> mergeOverlap(int[][] arr) {
        sort(arr, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> res = new ArrayList<>();
        int[] timeInt = {arr[0][0],arr[0][1]};
        res.add(timeInt);

        for (int i = 1; i < arr.length; i++) {
            int[] last = res.get(res.size() - 1);
            int[] curr = arr[i];

            // If current interval overlaps with the last merged
            // interval, merge them
            if (curr[0] <= last[1])
                last[1] = Math.max(last[1], curr[1]);
            else
                res.add(new int[]{curr[0], curr[1]});
        }

        return res;
    }
}


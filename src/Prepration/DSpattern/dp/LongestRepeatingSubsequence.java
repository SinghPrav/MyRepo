package Prepration.DSpattern.dp;

import java.util.HashMap;
import java.util.Map;

public class LongestRepeatingSubsequence {
    public static void main(String[] args) {
        /*
                "axxzxy"
                /\      /\
               1-x,2-x  2-x,4-x





        * */
        String s = "axxzxy";
     //   System.out.println("Recursion Length of Longest Repeating Subsequence: " + longestRepeatingSubsequence(s));
        System.out.println("Memoization Length of Longest Repeating Subsequence: " + memoLongestRepeatingSubsequence(s));
    }

    public static int memoLongestRepeatingSubsequence(String s) {
        Map<String, Integer> memo = new HashMap<>();
        return memoLrsHelper(s, 0, 0, memo);
    }

    private static int memoLrsHelper(String s, int i, int j, Map<String, Integer> memo) {
        String key= i+","+j;
        if(memo.containsKey(key)){
            return memo.get(key);
        }
        // Base case: If either index reaches the end of the string
        if (i >= s.length() || j >= s.length()) {
            return 0;
        }

        // If characters match and indices are different
        if (s.charAt(i) == s.charAt(j) && i != j) {
            int res = 1 + memoLrsHelper(s, i + 1, j +1, memo);
            memo.put(key, res);
            return res;
        } else {
            // If characters do not match, move one of the indices
            int combRes = Math.max(memoLrsHelper(s, i + 1, j, memo), memoLrsHelper(s, i, j + 1, memo));
            memo.put(key, combRes);
            return combRes;
        }
    }



    public static int longestRepeatingSubsequence(String s) {
        return lrsHelper(s, 0, 0);
    }

    // Helper function for recursion
    private static int lrsHelper(String s, int i, int j) {
        // Base case: If either index reaches the end of the string
        if (i >= s.length() || j >= s.length()) {
            return 0;
        }

        // If characters match and indices are different
        if (s.charAt(i) == s.charAt(j) && i != j) {
            return 1 + lrsHelper(s, i + 1, j +1);
        } else {
            // If characters do not match, move one of the indices
            return Math.max(lrsHelper(s, i + 1, j), lrsHelper(s, i, j + 1));
        }
    }


    // Main method to test the function

}

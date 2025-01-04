package Prepration.DSpattern.dp;

import java.util.HashMap;
import java.util.Map;

public class LongestPallindromeSubsequence {
    public static void main(String[] args) {
        String s = "aaaabbaa";
        //   System.out.println("Longest Palindromic Iterative Substring: " + longestPalindromicSubstring(s));
      //  System.out.println("Longest Palindromic Recursion Substring: " + recursion(s));
        System.out.println("Longest Palindromic Memoization Recursion Substring: " + memoRecursion(s));
    }

    public static String memoRecursion(String s) {
        Map<String, Boolean> memo = new HashMap<>();
        int n = s.length();
        int maxLen = Integer.MIN_VALUE;
        int sp = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (memoSolve(s, i, j, memo)) {
                    if (maxLen < j - i + 1) {
                        maxLen = j - i + 1;
                        sp = i;
                    }
                }
            }
        }
        return s.substring(sp, sp + maxLen);
    }

    public static boolean memoSolve(String s, int i, int j, Map<String, Boolean> memo) {
        String key= i+","+j;
        if(memo.containsKey(key)){
            return memo.get(key);
        }
        if (i >= j) {
            return true;
        }
        if (s.charAt(i) == s.charAt(j)) {
            boolean isMatched = memoSolve(s, i + 1, j - 1, memo);
            memo.put(key, isMatched);
            return isMatched;
        }
        memo.put(key, false);
        return false;
    }

    public static String recursion(String s) {
        int n = s.length();
        int maxLen = Integer.MIN_VALUE;
        int sp = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (solve(s, i, j)) {
                    if (maxLen < j - i + 1) {
                        maxLen = j - i + 1;
                        sp = i;
                    }
                }
            }
        }
        return s.substring(sp, sp + maxLen);
    }

    public static boolean solve(String s, int i, int j) {
        if (i >= j) {
            return true;
        }
        if (s.charAt(i) == s.charAt(j)) {
            return solve(s, i + 1, j - 1);
        }
        return false;
    }


    public static String longestPalindromicSubstring(String s) {
        int n = s.length();
        String longest = "";

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                String substring = s.substring(i, j + 1);
                if (isPalindrome(substring) && substring.length() > longest.length()) {
                    longest = substring;
                }
            }
        }

        return longest;
    }

    private static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}

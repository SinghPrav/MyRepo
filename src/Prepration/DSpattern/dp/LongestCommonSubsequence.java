package Prepration.DSpattern.dp;

import java.util.HashMap;
import java.util.Map;

public class LongestCommonSubsequence {
          /*  ("abcde" "ace")
               a==a
               (bcde,  ce)
                   / \
               (bcde,e)                 (cde,ce)
                / \   /\                     / \
              bcde "" cde,e                 c==c
                     / \   /\              ( de,e)
                   cde,""  de,e           / \    / \
                                        de,""       e ==e

           */

    public static void main(String[] args) {
        String s1= "abcde", s2 = "ace";
        Map<String, Integer> memo = new HashMap<>();
       int  count = commonSubsq(s1,s2,0,0, memo);
        System.out.println("Memo Count sq: "+count);
        count = commonSubsqRecursion(s1,s2,0,0);
        System.out.println("Recursion Count sq: "+count);
    }

    private static int commonSubsq(String s1, String s2, int i, int j, Map<String, Integer> memo) {
        String key = i+","+j;
        if(memo.containsKey(key)){
            return memo.get(key);
        }
        if(i>= s1.length() || j>= s2.length()){
            return 0;
        }
        if(s1.charAt(i)== s2.charAt(j)) {
            int res = 1 + commonSubsq(s1,s2, i+1, j+1, memo);
             memo.put(key, res);
             return res;
        }else {
            int comRes = Math.max(commonSubsq(s1,s2, i+1, j, memo), commonSubsq(s1,s2, i, j+1, memo));
            memo.put(key, comRes);
            return comRes;
        }
    }

    private static int commonSubsqRecursion(String s1, String s2, int i, int j) {
        if(i>= s1.length() || j>= s2.length()){
            return 0;
        }
        if(s1.charAt(i)== s2.charAt(j)) {
            int res = 1 + commonSubsqRecursion(s1,s2, i+1, j+1);
            return res;
        }else {
            int comRes = Math.max(commonSubsqRecursion(s1,s2, i+1, j), commonSubsqRecursion(s1,s2, i, j+1));
            return comRes;
        }
    }
}

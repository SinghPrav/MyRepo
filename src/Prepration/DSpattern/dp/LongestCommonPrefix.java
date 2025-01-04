package Prepration.DSpattern.dp;

import java.util.HashSet;
import java.util.Set;

import static java.lang.Math.log10;

public class LongestCommonPrefix {
    /*
        [1,10,100]
        [1000]
        1000/10-> 100, 100/10->10.....
     */
    public static void main(String[] args) {
        longestStringCommonPrefix();
       // longestTwoArrayIntegerCommonPrefix();
    }

    public static void longestStringCommonPrefix() {
        String[] strs = {"geek", "geeksforgeeks", "geeks" , "geezer"};
        if (strs == null || strs.length == 0) {

            System.out.println("No Longest Common Prefix: ");
        }
        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) {
            while (strs[i].indexOf(prefix) != 0) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) {
                    System.out.println("No Longest Common Prefix: ");
                }
            }
        }
        System.out.println("Longest Common Prefix: "+prefix);
    }
    private static void longestTwoArrayIntegerCommonPrefix() {
        int[] a={1,10,100};
        int[] b={1000};
        Set<Integer> first = new HashSet<>();
        for (int val: a) {
            while(val> 0 && !first.contains(val)){
                first.add(val);
                val = val/10;
            }
        }
        double res = 0;
        for (int num: b) {
            while(num> 0 && !first.contains(num)){
                num = num/10;
            }
            if(num>0){
                res = Math.max(res, log10(num)+1);
            }
        }
        System.out.println("Longest Common Prefix: "+res);
    }
}

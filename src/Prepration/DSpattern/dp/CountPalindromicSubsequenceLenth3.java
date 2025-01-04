package Prepration.DSpattern.dp;



import java.util.*;
import static java.util.Arrays.fill;

public class CountPalindromicSubsequenceLenth3 {
    /*  "abcab"
  start->  a_(b,c)a right index
  start->  b_(a,c)b right index

       * */
    public static void main(String[] args) {
        String s = "pbcpb"; //pbp, bcb,bpb,pcp
        int[] first = new int[26];
        int[] last = new int[26];
        fill(first, -1);
        fill(last, -1);

        for (int i = 0; i <s.length(); i++) {
        // set first and last index of char
            // start->  a_(b,c)a right index
            int curr = s.charAt(i)-'a';
            if(first[curr] == -1) {
                first[curr] = i;
            }
            last[curr] = i;
        }
        int ans = 0;
        for (int i = 0; i < 26; i++) {
            if(first[i] ==-1){
                continue;
            }
            Set<Character> middleSet = new HashSet<>();
            //Middel will in between of First and Last char
            for (int midle = first[i]+1; midle <last[i] ; midle++) {
                middleSet.add(s.charAt(midle));
            }
            ans+=middleSet.size();
        }
        System.out.println("Total count of Plindrom: "+ans);
    }
}

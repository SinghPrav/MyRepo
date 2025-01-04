package Prepration.DSpattern.dp;

import java.util.Arrays;
import java.util.List;

public class WordBreak {
    public static void main(String[] args) {
        /*  "leetcodemike" dict={"leet", "code", "mike"}
                 leet
 (idx+0)->    1->length/ 2->len/ 3->len/ 4-> len/
 l(eetcodemike)/ le(etcodemike)/ lee(tcodemike)/ [leet](codemike)
                                                   (idx+4)    1->length/ 2->len/ 3->len/ 4-> len/
                                                       c(odemike)/ co(demike)/ cod(emike)/ [code](codemike)
        * */

        String s = "leetcodemike";
        List<String> dictionary = Arrays.asList("leet", "code", "mike");
        int n = s.length();
        Boolean[] memo = new Boolean[n];
        boolean isFound = solWordBreak(s, 0, dictionary, memo);
        System.out.println("Word break: " + isFound);
    }

    private static boolean solWordBreak(String s, int idx, List<String> dictionary, Boolean[] memo) {
        if(idx == s.length())
            return true;
        if(memo[idx]!=null){
            return memo[idx];
        }
        for (int i = idx+1; i <= s.length(); i++) {
            String splitStr = s.substring(idx, i);
            if(dictionary.contains(splitStr) && solWordBreak(s, i, dictionary, memo)){
                return memo[idx] = true;
            }
        }
        return false;
    }

}

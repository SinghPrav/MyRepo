package Prepration.DSpattern.slidingwindow;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LongestSubstringWithoutRepeating {
    public static void main(String[] args) {
        String s = "tmmkshortmmps";
        System.out.println("Brute:--> "+bruteLongestUniqueSubstr(s));
        System.out.println("Optimised:--> "+lengthOfLongestSubstring(s));
    }

    public static int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int low = 0;
        int high = 0;
        int maxLength = 0;

        while (high < s.length()) {
            while (set.contains(s.charAt(high))) {
                set.remove(s.charAt(low));
                low++;
            }

            set.add(s.charAt(high));
            high++;

            maxLength = Math.max(maxLength, high - low);
        }

        return maxLength;
    }

    //O(n^2)
    static int bruteLongestUniqueSubstr(String s) {
        int n = s.length();
        int res = 0;

        for (int i = 0; i < n; i++) {

            // Initializing all characters as not visited
            Map<Character, Boolean> visited = new HashMap<>();

            for (int j = i; j < n; j++) {

                // If current character is visited,
                // Break the loop
                if (!visited.isEmpty() && visited.get(s.charAt(j)) != null) {
                    break;
                }
                else {

                    // Else update the result if this
                    // window is larger, and mark current
                    // character as visited.
                    res = Math.max(res, j - i + 1);
                    visited.put(s.charAt(j), true);
                }
            }
        }
        return res;
    }
}

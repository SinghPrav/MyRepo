package Prepration.codepractise.array;

public class LongestPallindromeSubstring {
    public static void main(String[] args) {
        String s = "forgeeksskeegfor";
        System.out.println("Brute--->"+bruteLongestPalSubstr(s));
    }

    static String bruteLongestPalSubstr(String s) {
        int n = s.length();
        if (n == 0) return "";

        int start = 0, maxLen = 1;

        // Traverse the input string
        for (int i = 0; i < n; i++) {
            // "[f0][o1][r2][g3][e4][e5][k6][s7][s8][k9][e10][e11][g12][f13][o14][r15]"
            for (int j = 0; j <= 1; j++) {
                int low = i;
                int hi = i + j;

                // Expand substring while it is a palindrome
                // and in bounds
                while (low >= 0 && hi < n && s.charAt(low) == s.charAt(hi)) {
                    int currLen = hi - low + 1;
                    if (currLen > maxLen) {
                        start = low;
                        maxLen = currLen;
                    }
                    low--;
                    hi++;
                }
            }
        }

        return s.substring(start, start + maxLen);
    }



}

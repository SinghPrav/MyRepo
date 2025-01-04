package Prepration.codepractise.string;

public class ReverseWords {
    public static void main(String[] args) {
        String s = "the sky is blue";
        System.out.println("" + reverseWordsInString(s));
    }

    private static String reverseWordsInString(String s) {

        if (s == null || s.length() == 0) {
            return "";
        }
        String sTrim = s.trim();
        String[] split = sTrim.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = split.length - 1; i >= 0; i--) {
            if (split[i].length() != 0) {
                sb.append(split[i]);
                if (i != 0) {
                    sb.append(" ");
                }
            }
        }

        return sb.toString();
    }
}

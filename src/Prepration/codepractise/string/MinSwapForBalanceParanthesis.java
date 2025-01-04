package Prepration.codepractise.string;

import java.util.Stack;

public class MinSwapForBalanceParanthesis {
    public static void main(String[] args) {
        String bracketString = "]]][[[";
        swapToBalanceStack(bracketString);
        swapToBalance(bracketString);
    }
    private static void swapToBalanceStack(String st) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < st.length(); i++) {
            char ch = st.charAt(i);
            if(ch=='['){
                stack.push(ch);
            }else if(!stack.empty()) {
                stack.pop();
            }
        }
        System.out.println("Min swap: "+(stack.size()+1)/2);
    }

    private static void swapToBalance(String st) {
        int bal =0;
        for (int i = 0; i < st.length(); i++) {
            char ch = st.charAt(i);
            if(ch=='['){
               bal++;
            }else if(bal>0) {
                bal--;
            }
        }
        System.out.println("Min swap: "+(bal+1)/2);
    }
}

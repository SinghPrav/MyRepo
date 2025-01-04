package Prepration.codepractise.string;

import java.util.Stack;

public class ParenthesisChecker {
    public static void main(String[] args) {
        String balanceString = "{([])}";
        String unBalString = "{([})]";
        if (isBalanced(unBalString)) {
            System.out.println("Balanced");
        } else {
            System.out.println("Not Balanced");
        }
    }

    private static boolean isBalanced(String s) {
        Stack<Character> paranStack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '{' || ch == '(' || ch == '[') {
                paranStack.push(ch);
            } else if (ch == '}' || ch == ')' || ch == ']') {
                if (paranStack.empty()) {
                    return false;
                }
                char top = paranStack.pop();
                return isMatching(top, ch);
            }
        }
        return paranStack.empty();
    }

    private static boolean isMatching(char open, char close) {
        return (open == '{' && close == '}') ||
                (open == '[' && close == ']') ||
                (open == '(' && close == ')');
    }
}

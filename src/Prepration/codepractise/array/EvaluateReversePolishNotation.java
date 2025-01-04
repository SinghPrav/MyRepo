package Prepration.codepractise.array;

import java.util.Stack;

public class EvaluateReversePolishNotation {
    public static void main(String[] args) {
        String[] tokens = {"4","13","5","/","+"};
       int out = evaluate(tokens);
        System.out.println("Output: "+ out);
    }

    private static int evaluate(String[] tokens) {
        Stack<String> rvn = new Stack<>();
        for (String op : tokens) {
            switch (op) {
                case "+":
                    String s1 = rvn.pop();
                    String s2 = rvn.pop();
                    int add = (Integer.parseInt(s1) + Integer.parseInt(s2));
                    rvn.push(String.valueOf(add));
                    break;
                case "-":
                    String a3 = rvn.pop();
                    String a4 = rvn.pop();
                    int sub = (Integer.parseInt(a4) - Integer.parseInt(a3));
                    rvn.push(String.valueOf(sub));
                    break;

                case "*":
                    String a5 = rvn.pop();
                    String a6 = rvn.pop();
                    int mul = (Integer.parseInt(a6) * Integer.parseInt(a5));
                    rvn.push(String.valueOf(mul));
                    break;
                case "/":
                    String a7 = rvn.pop();
                    String a8 = rvn.pop();
                    int div = (Integer.parseInt(a8) / Integer.parseInt(a7));
                    rvn.push(String.valueOf(div));
                    break;
                default:
                    rvn.push(op);
                    break;
            }
        }
        return Integer.parseInt(rvn.pop());
    }
}

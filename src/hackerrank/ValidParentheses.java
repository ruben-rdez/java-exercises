package hackerrank;

import java.util.Stack;

public class ValidParentheses {
    public static void main(String[] args) {
        String s = "{[()]}";
        System.out.println("Is valid parentheses: " + checkValidParentheses(s));
    }

    public static boolean checkValidParentheses(String s) {
        if (s.length() % 2 != 0) {
            return false;
        }

        Stack<Character> stack = new Stack<>();
        for(char ch: s.toCharArray()){
            if(ch == '(' || ch == '{' || ch == '['){
                stack.push(ch);
            } else {
                if(stack.isEmpty()){
                    return false;
                }
                char last = stack.pop();
                if ((ch == ')' && last != '(') ||
                    (ch == '}' && last != '{') ||
                    (ch == ']' && last != '[')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}

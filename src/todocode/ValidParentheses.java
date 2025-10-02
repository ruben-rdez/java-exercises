package todocode;

import java.util.Stack;

public class ValidParentheses {
    public static void main(String[] args) {
        // Dada una cadena de caracteres que contiene paréntesis, corchetes y llaves,
        // determina si la secuencia es válida. Una secuencia es válida si cada apertura
        // tiene su correspondiente cierre en el orden correcto.

        System.out.println(isValidParentheses("()"));       // true
        System.out.println(isValidParentheses("()[]{}"));   // true
        System.out.println(isValidParentheses("(]"));       // false
        System.out.println(isValidParentheses("([)]"));     // false
        System.out.println(isValidParentheses("{[]}"));     // true
    }

    public static boolean isValidParentheses(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                    (c == '}' && top != '{') ||
                    (c == ']' && top != '[')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}

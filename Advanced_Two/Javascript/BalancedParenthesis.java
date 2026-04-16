package Advanced_Two.Javascript;
// Check for balanced parentheses in an expression.

import java.util.Stack;

public class BalancedParenthesis {
    public static boolean isBalanced(String s) {
       
        Stack<Character> st = new Stack<>();
       
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                st.push(c);
            }
            else if (c == ')' || c == '}' || c == ']') {
                
                // No opening bracket
                if (st.isEmpty()) return false; 
                char top = st.peek();
                if ((c == ')' && top != '(') ||
                    (c == '}' && top != '{') ||
                    (c == ']' && top != '[')) {
                    return false;
                }
                
                // Pop matching opening bracket
                st.pop(); 
            }
        }
        
        // Balanced if stack is empty
        return st.isEmpty(); 
    }

    public static void main(String[] args) {
        String s = "[()()]{}";
        System.out.println((isBalanced(s) ? "true" : "false"));
    }
}


// [Approach 1] Using Stack - O(n) Time and O(n) Space
// We use a stack to ensure that every opening has a matching closing. Each opening is pushed onto the stack. 
// When a closing appears, we check if the stack has a corresponding opening to pop; if not, the string is unbalanced. 
// After processing the entire string, the stack must be empty for it to be considered balanced.
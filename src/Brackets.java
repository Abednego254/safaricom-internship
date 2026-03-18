import java.util.ArrayDeque;
import java.util.Deque;

/*
 * CODILITY LESSON 7: Stacks and Queues (Brackets)
 * Problem: Determine whether a given string of parentheses (multiple types) is properly nested.
 * 
 * Optimal Solution (O(N) Time, O(N) Space)
 * We use a Stack (ArrayDeque in Java is the modern, faster equivalent).
 * Push every opening bracket onto the stack. When we see a closing bracket, pop the top of the stack
 * and check if they match. If they don't, or if the stack is unexpectedly empty, the string is malformed.
 */
public class Brackets {
    public static int solution(String S) {
        Deque<Character> stack = new ArrayDeque<>();
        
        for (char c : S.toCharArray()) {
            // If it's an opening bracket, push it onto the top of the stack
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else {
                // If it's a closing bracket but we have no opening brackets waiting, it's invalid
                if (stack.isEmpty()) return 0; 
                
                // Pop the most recent opening bracket off the stack and check if it matches the closing one
                char top = stack.pop();
                if (c == ')' && top != '(') return 0;
                if (c == '}' && top != '{') return 0;
                if (c == ']' && top != '[') return 0;
            }
        }
        
        // If we processed everything and the stack is perfectly empty, the string was properly nested!
        return stack.isEmpty() ? 1 : 0; 
    }

    public static void main(String[] args) {
        System.out.println(solution("{[()()]}")); // Output: 1
        System.out.println(solution("([)()]")); // Output: 0
    }
}

/*The question goes here: leetcode 20
You are given a string s consisting of the following characters: '(', ')', '{', '}', '[' and ']'.

The input string s is valid if and only if:

Every open bracket is closed by the same type of close bracket.
Open brackets are closed in the correct order.
Every close bracket has a corresponding open bracket of the same type.
Return true if s is a valid string, and false otherwise.

Example 1:

Input: s = "[]"

Output: true
Example 2:

Input: s = "([{}])"

Output: true
Example 3:

Input: s = "[(])"

Output: false
Explanation: The brackets are not closed in the correct order.

Constraints:

1 <= s.length <= 1000
*/
//The code goes here
class Solution {
    public boolean isValid(String s) {
        // Early exit: if the string length is odd, it cannot be valid.
        // Every opening bracket needs a matching closing bracket, so valid
        // strings must always have an even number of characters.
        if (s.length() % 2 != 0) return false;

        // Create a stack to keep track of opening brackets.
        // The most recently opened bracket must be closed first (LIFO order).
        Stack<Character> stack = new Stack();

        // Convert the string to a character array and iterate through each one.
        for (char c : s.toCharArray()) {
            
            // If the character is any type of OPENING bracket, push it onto the stack.
            // We will wait for its matching closing bracket to appear later.
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            }
            // Otherwise, the character is a CLOSING bracket.
            else {
                // If the stack is empty, there is no opening bracket to match with.
                // This means we have an unmatched closing bracket — invalid.
                if (stack.isEmpty()) return false;
                
                // Pop the most recent opening bracket from the top of the stack.
                // It is the only one eligible to be closed right now.
                char top = stack.pop();
                
                // Check if the closing bracket matches the opening bracket we just popped.
                // If any of these three mismatch cases is true, the string is invalid.
                if ((c == ')' && top != '(') || 
                    (c == '}' && top != '{') ||
                    (c == ']' && top != '[')) {
                        return false;
                }
            }
        }

        // After processing all characters, the stack must be completely empty.
        // If anything remains, it means there were opening brackets that were
        // never closed (e.g., "(((" or "()(").
        return stack.isEmpty();
    }
}

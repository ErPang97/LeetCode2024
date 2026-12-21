class Solution {
    /**
    P:
        Given  
            - a string s containing just open and closed '(', '{' and '['
        
        Want:
            - a boolean saying if s is valid
            - s is valid if:
                - open brackets closed by same type
                - open brackets must be closed in the correct order
                - every close bracket has a corresponding open bracket
    E:
        - ex1: '(' immediately followed by  ')' so it's valid
        - ex2: each open bracket immediately followed by corresponding closed so this makes sense
        - ex3: neither have a corresponding open/closed pair
        - ex4: square brackets closed first, then the outer parantheses so is good
        - ex5: square can't be closed because it's not immeddiately followed by ] and thus 
        the parantheses can't be closed either

    D:
        - a Stack should do
    A:
        - init a stack
        - iterate through s:
            - if char at index is an open bracket, push to top of stack
            - else check if top of stack is matching bracket
                - pop if so
        
        - if stack empty
            - return true
        false otherwise
    C:
     */
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        Map<Character, Character> closeToOpen = new HashMap<>();
        closeToOpen.put('}', '{');
        closeToOpen.put(')', '(');
        closeToOpen.put(']', '[');

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (closeToOpen.containsKey(c)) {
                if (!stack.isEmpty() && stack.peek() == closeToOpen.get(c)) {
                    stack.pop();
                } else { // we found a close bracket where top is not corresponding
                    return false;
                }
            } else {
                stack.push(c);
            }
        }

        if (stack.size() > 0) {
            return false;
        }
        return true;
        
    }
}
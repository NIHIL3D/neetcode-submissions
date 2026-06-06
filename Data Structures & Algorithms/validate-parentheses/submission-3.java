class Solution {
    public boolean isValid(String s) {
        if (s.length() <2)
            return false;
        Map<Character, Character> brackets = new HashMap<>(3);
        brackets.put(')', '(');
        brackets.put('}', '{');
        brackets.put(']', '[');
        Stack<Character> stack = new Stack<Character>();
        for (char c : s.toCharArray()) {
            if(stack.empty()){
                stack.push(c);
            }else{
                if(!brackets.containsKey(c)){
                    stack.push(c);
                }
                else if(stack.pop().equals(brackets.get(c))){
                    continue;
                }
                else {
                    return false;
                }
            }
        }
        if(!stack.empty())
            return false;
        return true;
    }
}

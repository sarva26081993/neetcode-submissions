

class Solution {
    public boolean isValid(String s) {

        Stack<Character> charStack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            switch (s.charAt(i)) {

                case '(':
                    charStack.push(')');
                    break;

                case '[':
                    charStack.push(']');
                    break;

                case '{':
                    charStack.push('}');
                    break;

                case ')':
                case ']':
                case '}':

                    if (charStack.isEmpty()) {
                        return false;
                    }

                    if (charStack.pop() != s.charAt(i)) {
                        return false;
                    }
                    break;
            }
        }

        return charStack.isEmpty();
    }
}

public class balancedBrackets {

    public static boolean isBalanced(String s) {
        CharStack stack = new CharStack(s.length());

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char open = stack.pop();
                if (!matches(open, ch)) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')')
            || (open == '[' && close == ']')
            || (open == '{' && close == '}');
    }

    public static void main(String[] args) {
        System.out.println("{[()]} -> " + isBalanced("{[()]}"));
        System.out.println("([)] -> " + isBalanced("([)]"));
        System.out.println("(( -> " + isBalanced("(("));
        System.out.println("a(b)c -> " + isBalanced("a(b)c"));
        System.out.println("] -> " + isBalanced("]"));
        System.out.println("empty -> " + isBalanced(""));
    }
}


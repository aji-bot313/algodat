package algodat.stack;

public class InfixToPostfix {
    static int prec(char c) {
        return (c == '+' || c == '-') ? 1 : (c == '*' || c == '/') ? 2 : 0;
    }

    public static String convert(String s) {
        StringBuilder r = new StringBuilder();
        LinkedStack st = new LinkedStack();
        for (char c : s.toCharArray()) {
            if (Character.isWhitespace(c)) {
                continue;
            } else if (Character.isLetterOrDigit(c)) {
                r.append(c);
            } else if (c == '(') {
                st.push(c);
            } else if (c == ')') {
                while (!st.isEmpty() && st.peek() != '(') {
                    r.append((char) st.pop());
                }
                if (st.isEmpty()) {
                    throw new IllegalArgumentException("Unmatched ')'");
                }
                st.pop();
            } else {
                while (!st.isEmpty() && prec((char) st.peek()) >= prec(c)) {
                    r.append((char) st.pop());
                }
                st.push(c);
            }
        }
        while (!st.isEmpty()) {
            r.append((char) st.pop());
        }
        return r.toString();
    }
}

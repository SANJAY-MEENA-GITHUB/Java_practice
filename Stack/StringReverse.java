import java.util.Stack;

public class StringReverse {

    public static String reverseSting(String str) {
        Stack<Character> s = new Stack<>();
        int idx = 0;

        while (idx < str.length()) {
            s.push(str.charAt(idx));
            idx++;
        }

        StringBuilder res = new StringBuilder();

        while (!s.isEmpty()) {
            char c = s.pop();
            res.append(c);
        }

        return res.toString();
    }

    public static void main(String[] args) {
        String str = "abc";
        String result = reverseSting(str);
        System.out.println(result);

    }

}

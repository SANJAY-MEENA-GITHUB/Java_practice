import java.util.ArrayList;

//Stack implementation using ArrayList
public class StackImpUsgArrayList {
    static class STK {
        static ArrayList<Integer> list = new ArrayList<>();

        // check stack is empty or not
        public static boolean isEmpty() {
            return list.size() == 0;
        }

        // add element in stack
        public static void push(int data) {
            list.add(data);
        }

        // delete element from stack
        public static int pop() {
            if (isEmpty()) {
                return -1;
            }
            int top = list.get(list.size() - 1);
            list.remove(list.size() - 1);
            return top;
        }

        // peak operation on stack
        public static int peak() {
            if (isEmpty()) {
                return -1;
            }
            int top = list.get(list.size() - 1);
            return top;
        }
    }

    public static void main(String[] args) {
        STK s = new STK();
        s.push(1);
        s.push(2);
        s.push(3);

        while (!s.isEmpty()) {
            System.out.println(s.peak());
            s.pop();

        }

    }
}
// package Stack;

//Stack implementation using LinkedList
public class StackImpUsgLinkedList {
    // node structure
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;

        }
    }

    static class Stack {

        Node head = null; // head initialization

        // check stack is empty or not
        public boolean isEmpty() {
            return head == null;
        }

        // add element in stack
        public void push(int data) {
            Node newNode = new Node(data);
            if (isEmpty()) {
                head = newNode;
                return;
            }
            newNode.next = head;
            head = newNode;
        }

        // delete elemeent from stack
        public int pop() {
            if (isEmpty()) {
                return -1;
            }
            int top = head.data;
            if (head.next == null) {
                head = null;
                return top;
            }
            head = head.next;
            return top;
        }

        // peek
        public int peek() {
            if (isEmpty()) {
                return -1;
            }
            return head.data;
        }

    }

    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);

        while (!s.isEmpty()) {
            System.out.println(s.peek());
            s.pop();

        }

    }

}

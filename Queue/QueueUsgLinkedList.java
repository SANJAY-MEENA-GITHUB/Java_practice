public class QueueUsgLinkedList {
    // Node structure
    static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static class Queue {
        static Node head = null;
        static Node tail = null;

        public static boolean isEmpty() {
            return head == null && tail == null;
        }

        // add element
        public static void add(int data) {
            Node newNode = new Node(data);
            // first element add
            if (head == null) {
                head = tail = newNode;
                return;
            }
            tail.next = newNode;
            tail = newNode;
        }

        // remove element
        public static int remove() {
            // if queue is empty
            if (head == null) {
                System.out.println("Queue is empty");
                return -1;
            }
            int data = head.data;
            // if queue has single element
            if (tail == head) {
                head = tail = null;
            } else {
                head = head.next;
            }

            return data;
        }

        // peek()
        public static int peek() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            return head.data;
        }

    }

    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }

    }

}

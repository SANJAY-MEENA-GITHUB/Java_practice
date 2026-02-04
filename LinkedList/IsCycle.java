public class IsCycle {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head; // head of linkedlist
    public static Node tail; // tail of linkedlist

    // detect cycle in linkedlist
    public static boolean isCycle() {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    // Remove cycle in linedlist
    public static void removeCycle() {
        // step1. detect cycle
        Node slow = head;
        Node fast = head;
        boolean cycle = false; // to cycle exist or not
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                cycle = true; // cycle found
                break;
            }
        }
        // if cycle not exist the return
        if (cycle == false) {
            return;
        }

        slow = head;

        // edge case: cycle starts at head
        if (slow == fast) {
            while (fast.next != slow) {
                fast = fast.next;
            }
            fast.next = null;
            return;
        }

        // step2. find meeting point
        Node prev = null; // to track last node
        while (slow != fast) {
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }
        // step3. remove cycle
        prev.next = null;
    }

    public static void main(String args[]) {

        // cycle starts from head
        head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = head; // create loop in ll

        // cycle starts from any mid point
        // head = new Node(1);
        // Node temp = new Node(2);
        // head.next = temp;
        // head.next.next = new Node(3);
        // head.next.next.next = temp; // create loop in ll

        // IsCycle ll = new IsCycle();
        System.out.println(isCycle());

        removeCycle();
        System.out.println(isCycle());

    }

}

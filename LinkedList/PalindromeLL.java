public class PalindromeLL {
    // node structure
    public class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head; // head of linkedlist
    public static Node tail; // tail of linkedlist
    public static int size; // to track size of linked list

    // add element at begning of linkedlist
    public void addFirst(int data) {
        // step1. create new node
        Node newNode = new Node(data);
        size++;

        // if empty linked list
        if (head == null) {
            // Node newNode=new Node(data);
            head = tail = newNode;
            return;
        }

        // step2. newNode->next=head
        newNode.next = head;

        // step3. head=newNode
        head = newNode;
    }

    // add element at end of linkedlist
    public void addLast(int data) {
        // step1. create new node
        Node newNode = new Node(data);
        size++;

        if (head == null) {
            head = tail = newNode;
            return;
        }

        // step2. tail->next =newNode
        tail.next = newNode;

        // step3. tail=newNode
        tail = newNode;
    }

    // find mid node of linked list
    // slow fast approach
    public Node midNodeFind(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow; // slow is midNode
    }

    public boolean checkPalindrome() {
        // base case
        if (head == null || head.next == null) {
            return true;
        }
        // step1. find mid node
        Node midNode = midNodeFind(head);

        // step2. reverse right half of linkedlist
        Node prev = null;
        Node curr = midNode;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node right = prev; // right half head
        Node left = head;

        // step3. check left half==righ half
        while (right != null) {
            if (left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.next;
        }
        return true;
    }

    // print linked list
    public void print() {
        if (head == null) {
            System.out.println("Linked list empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "-> ");
            temp = temp.next;
        }
        System.out.println("null");

    }

    public static void main(String args[]) {
        PalindromeLL ll = new PalindromeLL();
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addLast(1);
        ll.addLast(2);

        ll.print();

        System.out.println(ll.checkPalindrome());

    }
}

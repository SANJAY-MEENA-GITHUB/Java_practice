public class zigZagOrder {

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
    public static Node tail;

    // add element at begning of linkedlist
    public void addFirst(int data) {
        // step1. create new node
        Node newNode = new Node(data);
        // size++;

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

    // zig zag order
    public void zigZagOrder(Node head) {
        // step1. find mid node of linked list
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node midNode = slow;

        // step2. reverse right half of linked list
        Node prev = null;
        Node curr = midNode.next;
        midNode.next = null;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        Node leftHead = head;
        Node rightHead = prev;
        Node nextL, nextR;

        // step3. alternate merge : zig zag merge
        while (leftHead != null && rightHead != null) {
            nextL = leftHead.next;
            leftHead.next = rightHead;
            nextR = rightHead.next;
            rightHead.next = nextL;

            rightHead = nextR;
            leftHead = nextL;

        }
    }

    public static void main(String args[]) {
        // mergeSortLL ll = new mergeSortLL();
        zigZagOrder ll = new zigZagOrder();
        ll.addFirst(10);
        ll.addFirst(20);
        ll.addFirst(30);
        ll.addFirst(40);
        ll.addFirst(50);

        ll.print();
        ll.zigZagOrder(ll.head);

        ll.print();

    }

}

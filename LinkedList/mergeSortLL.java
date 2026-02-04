public class mergeSortLL {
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

    // find mid node of ll
    public Node getMid(Node head) {
        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow; // mid node

    }

    // merge two sorted linkedlist
    public Node merge(Node head1, Node head2) {
        Node mergedLL = new Node(-1);
        Node temp = mergedLL;

        while (head1 != null && head2 != null) {
            if (head1.data <= head2.data) {
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            } else {
                temp.next = head2;
                head2 = head2.next;
                temp = temp.next;
            }

        }

        while (head1 != null) {
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;

        }

        while (head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;

        }

        return mergedLL.next;
    }

    // merge Sort on linked list
    public Node mergeSort(Node head) {
        // base case
        if (head == null || head.next == null) {
            return head;
        }
        // step1. find mid of linked list
        Node mid = getMid(head);

        // step2. divide in left & right half
        Node rightHead = mid.next;
        mid.next = null;
        Node newLeft = mergeSort(head);
        Node newRight = mergeSort(rightHead);

        // step3. merge left and right sorted half
        return merge(newLeft, newRight);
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
        mergeSortLL ll = new mergeSortLL();
        ll.addFirst(10);
        ll.addFirst(20);
        ll.addFirst(30);
        ll.addFirst(40);
        ll.addFirst(50);

        ll.print();

        ll.head = ll.mergeSort(ll.head);
        ll.print();

    }

}

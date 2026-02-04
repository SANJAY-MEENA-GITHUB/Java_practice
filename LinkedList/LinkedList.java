// import javax.sound.midi.SysexMessage;

public class LinkedList {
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

    // add element in middle of linked list
    public void add(int idx, int data) {
        // when add at 0 index
        if (idx == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;
        // find the previous node of given index
        while (i < idx - 1) {
            temp = temp.next;
            i++;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    // remove first element of linkedlist
    public int removeFirst() {
        if (size == 0) {
            System.out.println("LinkedList is empty..");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }

        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    // remove last element of linkedlist
    public int removeLast() {
        if (size == 0) {
            System.out.println("LinkedList is empty.");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }
        // reach to previous node of tail
        Node prev = head;
        for (int i = 0; i < size - 2; i++) {
            prev = prev.next;
        }

        int val = tail.data; // val=prev.next.data
        prev.next = null;
        tail = prev;
        size--;
        return val;

    }

    // search a key in linkedlist(Iterative search)
    public int iterativeSearch(int key) {
        Node temp = head;
        int i = 0;

        while (temp != null) {
            if (temp.data == key) {
                return i;
            }
            temp = temp.next;
            i++;
        }
        return -1;
    }

    // search a key in linkedlist(Recursive search)
    public int helper(Node head, int key) {
        if (head == null) {
            return -1;
        }

        if (head.data == key) {
            return 0;
        }

        int idx = helper(head.next, key);
        if (idx == -1) {
            return -1;
        }

        return idx + 1;
    }

    public int recursiveSearch(int key) {
        return helper(head, key);
    }

    // Reverse LinkedList
    public void reverse() {
        Node prev = null;
        Node curr = tail = head;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    // Remove nth node from last
    public void removeNthNodeFromLast(int n) {
        int sz = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            sz++;
        }

        // if n==size of linkedlist
        if (n == sz) {
            head = head.next;
            return;
        }

        int i = 1;
        Node prev = head;
        while (i < sz - n) {
            prev = prev.next;
            i++;
        }

        prev.next = prev.next.next;
        return;
    }

    // check cycle is exist in linkked list or not
    public boolean isCycle() {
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
        LinkedList ll = new LinkedList();
        ll.addFirst(20);
        ll.addFirst(10);
        ll.addLast(30);
        ll.addLast(40);

        // ll.print();
        ll.add(2, 9);
        ll.print();

        // ll.removeFirst();
        // ll.print();

        // ll.removeLast();
        // ll.print();

        // System.out.println("Size of linkedlist: " + size);

        // System.out.println(ll.iterativeSearch(9));
        // System.out.println(ll.iterativeSearch(10));

        // System.out.println(ll.recursiveSearch(9));
        // System.out.println(ll.recursiveSearch(10));

        // ll.print();
        // ll.reverse();
        ll.removeNthNodeFromLast(3);
        ll.print();

    }
}
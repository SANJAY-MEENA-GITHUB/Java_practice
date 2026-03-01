public class CircularQueUsgArray {
    static class Queue {
        int arr[];
        int size;
        int rear;
        int front;

        Queue(int n) {
            size = n;
            arr = new int[n];
            rear = -1;
            front = -1;

        }

        // check is empty or not
        public boolean isEmpty() {
            return rear == -1 && front == -1;
        }

        // check is full or not
        public boolean isFull() {
            return (rear + 1) % size == front;
        }

        // add element
        public void enqueue(int data) {
            if (isFull()) {
                System.out.println("Queue is full ");
                return;
            }

            // add 1st element
            if (front == -1) {
                front = 0;
            }
            rear = (rear + 1) % size;
            arr[rear] = data;
        }

        // remove element
        public int dequeue() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            int result = arr[front];

            // last element delete
            if (rear == front) {
                rear = front = -1;
            } else {
                front = (front + 1) % size;
            }
            return result;
        }

        // peek()
        public int peek() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            return arr[front];
        }

    }

    public static void main(String[] args) {
        Queue q = new Queue(4);
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.enqueue(4);

        q.dequeue();

        q.enqueue(5);

        q.dequeue();

        q.enqueue(6);

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.dequeue();
        }

    }
}

public class QueueUsgArray {
    static class Queue {
        int arr[];
        int size;
        int rear;
        int front = 0;

        Queue(int n) {
            size = n;
            arr = new int[n];
            rear = -1;

        }

        // check is empty or not
        public boolean isEmpty() {
            return rear == -1;
        }

        // add element
        public void enqueue(int data) {
            if (size - 1 == rear) {
                System.out.println("Queue is full ");
                return;
            }
            rear = rear + 1;
            arr[rear] = data;
        }

        // remove element
        public int dequeue() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }
            int data = arr[0];
            for (int i = 0; i < rear; i++) {
                arr[i] = arr[i + 1];
            }
            rear = rear - 1;
            return data;
        }

        // peek()
        public int peek() {
            if (isEmpty()) {
                System.out.println("Queue is empty");
                return -1;
            }

            return arr[0];
        }

    }

    public static void main(String[] args) {
        Queue q = new Queue(5);
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.enqueue(4);

        q.dequeue();

        while (!q.isEmpty()) {
            System.out.println(q.peek());
            q.dequeue();
        }

    }
}
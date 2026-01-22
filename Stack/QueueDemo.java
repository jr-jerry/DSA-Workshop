class SimpleQueue {

    int[] queue;
    int front;
    int rear;
    int capacity;

    SimpleQueue(int size) {
        capacity = size;
        queue = new int[capacity];
        front = 0;
        rear = -1;
    }

    void enqueue(int data) {
        if (rear == capacity - 1) {
            System.out.println("Queue is full");
            return;
        }
        rear++;
        queue[rear] = data;
        System.out.println(data + " inserted into queue");
    }

    void dequeue() {
        if (front > rear) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.println(queue[front] + " removed from queue");
        front++;
    }

    void peek() {
        if (front > rear) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.println("Front element is: " + queue[front]);
    }

    void display() {
        if (front > rear) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.print("Queue elements: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }
}
public class QueueDemo {
    public static void main(String[] args) {

        SimpleQueue q = new SimpleQueue(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.display();

        q.dequeue();
        q.peek();

        q.display();
    }
}

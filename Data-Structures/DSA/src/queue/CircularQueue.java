package DSA.src.queue;
public class CircularQueue {
    public static void main(String[] args) {
        Queue queue = new Queue(4);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(5);
        queue.enqueue(99);

        System.out.println(queue.dequeue()); // 10

        queue.enqueue(12);
        queue.enqueue(32); // Queue Full

        System.out.println("Peek " + queue.peek()); // 20

        System.out.println(queue.dequeue()); // 20
        System.out.println(queue.dequeue()); // 5
        System.out.println(queue.dequeue()); // 99
        System.out.println(queue.dequeue()); // 12

        queue.show();
    }
}

class Queue {
    private int front;
    private int rear;
    private int size;
    private int capacity;
    private int[] arr;

    public Queue(int capacity) {        
        this.capacity = capacity;
        arr = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(int data) {
        if (isFull()) {
            System.out.println("Queue is Full");
            return;
        }
        rear = (rear + 1) % capacity;
        arr[rear] = data;
        size++;
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is Empty");
        }
        int data = arr[front];
        front = (front + 1) % capacity;
        size--;
        return data;
    }

    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is Empty");
        }
        return arr[front];
    }
    
    public boolean isFull() {
        return size == capacity;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void show() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.print(arr[(front + i) % capacity] + " ");
        }
        System.out.println();
    }
}

// Implementation of queue using stack 
package Advanced;

import java.util.Stack;

public class Queue {
    static class myQueue {
        private Stack<Integer> s = new Stack<>();

        void enqueue(int x) {
            s.push(x);
        }

        void dequeue() {
            if (s.isEmpty()) {
                System.out.println("Queue Underflow");
                return;
            }

            int x = s.pop();

            if(s.isEmpty()) {
                return;
            }

            dequeue();

            s.push(x);
        }
        int front() {
            if (s.isEmpty()) {
                System.out.println("Queue is Empty");
                return -1;
            }

            int x = s.pop();

            if(s.isEmpty()) {
                s.push(x);
                return x;
            }

            int item = front();

            s.push(x);
            return item;
        }
        int size() {
            return s.size();
        }

        public static void main(String[] args)
        {
            myQueue q = new myQueue();

            q.enqueue(1);
            q.enqueue(2);
            q.enqueue(3);

            System.out.println("Front: " + q.front());
            System.out.println("Size: " + q.size());

            q.dequeue();
            System.out.println("Front: " + q.front());
            System.out.println("Size: " + q.size());
        }
    }
}

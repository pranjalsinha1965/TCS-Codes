package LinkedList;
import java.util.Scanner;

public class takeInput {

    public static class Node<T> {
        public T data;
        public Node<T> next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node<Integer> takeInput() {
        Scanner s = new Scanner(System.in);
        Node<Integer> head = null;

        int data = s.nextInt();

        while (data != -1) {
            Node<Integer> currentNode = new Node<Integer>(data);

            if (head == null) {
                head = currentNode;
            } else {
                Node<Integer> tail = head;
                while (tail.next != null) {
                    tail = tail.next;
                }
                tail.next = currentNode;
            }

            data = s.nextInt();
        }

        return head; // ✅ Important
    }
    public static void main(String[] args)
    {
        Node<Integer> head = takeInput();

        Node<Integer> temp = head;

        while(temp != null)
        {
            System.out.print(temp.data + " ");
            temp = temp.next; 
        }
    }
}
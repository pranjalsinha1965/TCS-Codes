package DSA.src.linkedlist; 

public class LinkedListCode{
	public static void main(String[] args) {
		Linkedlist nums = new Linkedlist();
		nums.add(5);
		nums.add(9);
		nums.add(6);
		nums.addFirst(6);
		System.out.println(nums);
		nums.addFirst(7);
		nums.delete(9);
		nums.printValues();
	}
}

class Node{
	int data;
	Node next; 
	public Node(int data)
	{
		this.data = data;
		next = null; 
	}
}

class Linkedlist
{
	Node head = null;
	public void add(int data)
	{
		Node newNode = new Node(data);
		Node current = head;
		if(head == null)
			head = newNode;
		else {
			while(current.next != null)
				current = current.next;
			current.next = newNode;
		}	
	}
	public void printValues() 
	{
		Node current = head;	
		while(current != null)
		{
			System.out.print(current.data + " ");
			current = current.next;
		}
		System.out.println();
	}
	public void addFirst(int data)
	{
		Node newNode = new Node(data);
		newNode.next = head;
		head = newNode;
	}
	public void delete(int data) 
	{
		Node current = head;
		while(current.next != null && current.next.data != data) {
			current = current.next;
		}	
		if(current.next != null)
		{
			current.next = current.next.next;
		}
	}
}


// implementation of stack using deque 



// import java.util.*;
// public class Main{
// 	public static void main(String args[])
// 	{
// 		Deque<Integer> stack = new ArrayDeque<>();
// 		stack.push(10);
// 		stack.push(20);
// 		stack.push(30);
// 		System.out.println(stack.pop() + " popped out from stack ");
// 		System.out.println("Top element is: " + stack.peek()); 
// 	}
// }

// In the below implementation, we use back (or rear) of stack to do both insertions and deletions. 
// Please note that the time complexities of all the operations (insertions and deletions at both ends) in a deque is O(1). 
// So the time complexity of the below implementation is O(1) only.

// In Java, the deque implementation of stack is preferred over standard Stack class, because the standard Stack class is legacy class and mainly designed for multi threaded environment.
// In Python, there is no standard stack class, so we can either use list or deque. 
// The deque implementation is preferred because it is optimized for insertion and deletion at ends.



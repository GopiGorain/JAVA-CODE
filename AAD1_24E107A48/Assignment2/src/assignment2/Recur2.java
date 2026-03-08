package assignment2;

import java.util.Scanner;

public class Recur2 {
	static int fact(int n) 
	{
		if(n==0 || n==1)
		{
			return 1;
		}
		return n*fact(n-1);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value :");
		int n=sc.nextInt();
		int ans=fact(n);
		System.out.println(ans);
		
				

	}

}
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    // Add element to end of list
    public void append(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Print linked list
    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}

public class Main {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();

        ll.append(10);
        ll.append(20);
        ll.append(30);

        ll.printList();  // Output: 10 -> 20 -> 30 -> null
    }
}

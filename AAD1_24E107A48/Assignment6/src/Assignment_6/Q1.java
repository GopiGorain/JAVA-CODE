package Assignment_6;




public class Q1 {
	class Node {
	    int data;
	    Node next;

	    Node(int data) {
	        this.data = data;
	        this.next = null;
	    }
	}

	class Q2 {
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
    public static void main(String[] args) {
        Q2 ll = new Q2();

        ll.append(10);
        ll.append(20);
        ll.append(30);

        ll.printList();  // Output: 10 -> 20 -> 30 -> null
    }
}
package assignment6;

class LinkedList {

   
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head; 

 
    public void insert(int data) {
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

  
    public void delete(int key) {
        Node current = head;
        Node prev = null;

      
        if (current != null && current.data == key) {
            head = current.next;
            return;
        }

    
        while (current != null && current.data != key) {
            prev = current;
            current = current.next;
        }

       
        if (current == null) {
            System.out.println("Value " + key + " not found.");
            return;
        }

      
        prev.next = current.next;
    }

    
    public boolean search(int key) {
        Node current = head;

        while (current != null) {
            if (current.data == key) {
                return true;
            }
            current = current.next;
        }

        return false;
    }

    public void display() {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }
    
    public static void main(String[] args) 
    {
        LinkedList list = new LinkedList();

        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);

        System.out.print("Linked List: ");
        list.display();

        System.out.println("Search 30: " + list.search(30));
        System.out.println("Search 50: " + list.search(50));

        list.delete(20);
        System.out.print("After deleting 20: ");
    }
}


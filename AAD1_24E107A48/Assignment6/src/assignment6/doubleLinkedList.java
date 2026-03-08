package assignment6;

public class doubleLinkedList {

    // Node structure
    static class Node {
        int data;
        Node prev, next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    // Doubly Linked List
    static class DoublyLinkedList {
        Node head;

        // Insert at end
        public void insert(int data) {
            Node newNode = new Node(data);

            if (head == null) {
                head = newNode;
                return;
            }

            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
            newNode.prev = temp;
        }

        // Search for a key
        public Node search(int key) {
            Node temp = head;
            while (temp != null) {
                if (temp.data == key)
                    return temp;
                temp = temp.next;
            }
            return null; // not found
        }

        // Delete a node with a given key
        public void delete(int key) {
            Node temp = search(key);

            if (temp == null) {
                System.out.println("Value not found!");
                return;
            }

            // If deleting the head
            if (temp == head) {
                head = temp.next;
                if (head != null)
                    head.prev = null;
                return;
            }

            // Middle or last node
            if (temp.prev != null)
                temp.prev.next = temp.next;

            if (temp.next != null)
                temp.next.prev = temp.prev;
        }

        // Display list
        public void display() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " <-> ");
                temp = temp.next;
            }
            System.out.println("NULL");
        }
    }

    // Main method
    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();

        dll.insert(10);
        dll.insert(20);
        dll.insert(30);
        dll.insert(40);

        System.out.print("List: ");
        dll.display();

        System.out.println("Searching for 30...");
        Node n = dll.search(30);
        System.out.println(n != null ? "Found!" : "Not Found");

        System.out.println("Deleting 20...");
        dll.delete(20);

        System.out.print("List after deletion: ");
        dll.display();
    }
}


package Assignment4;



public class LinkedList1 {
    Node head;
    class Node
    {
    
        int data;
        Node next;
        // Node(int data)
        // {
        //     this.data=data;
        //     this.next=null;
        // }
    }
        public void addNode(int data)
        {
            Node newNode=new Node();
            newNode.data=data;
            newNode.next=null;
            
            if(head == null)
            {
                head=newNode;
                return;
            }
            newNode.next=head;
            head=newNode;
    }
    public void addEnd(int data)
    {
        Node newNode=new Node();
        newNode.data=data;
        newNode.next=null;

        if(head == null)
        {
            head = newNode;
            return;
        }
        

        Node currNode=head;
        while(currNode.next !=null)
        {
            currNode=currNode.next;
        }
        currNode.next=newNode;

    }

    static Node reverse(Node head)
    {

        Node prev = null;
        Node curr = head;
        
        while(curr != null)
        {
            Node nextNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextNode;
            
        }

        return prev;
    }
    
    public void printList()
    {
        Node currNode=head;
        while(currNode!=null)
        {
            System.out.print(currNode.data+"->");
            currNode=currNode.next;
        }
        System.out.print("null");
    }

    public static void main(String[] args) 
    {
        LinkedList1 l=new LinkedList1();
        l.addEnd(1);
        l.addEnd(2);
        l.addEnd(3);
        l.addEnd(4);
        l.addEnd(5);
        l.printList();

        Node head = reverse(l.head);


        System.out.println();
        Node currNode=head;
        while(currNode!=null)
        {
            System.out.print(currNode.data + "->");
            currNode=currNode.next;
        }
        System.out.print("null");

        
    }
}

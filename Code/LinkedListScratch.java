public class LinkedListScratch 
{
    Node head;
    class Node
    {
        String data;
        Node next;

        Node(String data) //constructor
        {
            this.data=data;
            this.next=null; //default-null for all
        }
    }
    //add first
    public void addFirst(String data)
    {
        Node newNode=new Node(data);
        if(head==null)
        {
            head=newNode;
            return;
        }
        newNode.next=head;
        head =newNode;
    }
    //add last 
    public void addLast(String data)
    {
        Node newNode=new Node(data);
        if(head==null)
        {
            head=newNode;
            return;
        }
        Node currNode=head;
        while(currNode.next !=null)
        {
            currNode.next=newNode;
        }
        currNode.next=newNode;

    }
    public void printList()
    {
        Node currNode=head;
        while(currNode !=null)
        {
            System.out.print(currNode.data);
            currNode=currNode.next;
        }
        System.out.print(" NULL");
    }
    //remove last 
    // public void removeFirst()
    // {
    //     Node newNode=new Node(data);
    //     {

    //     }
    // }

    public static void main(String[] args) {
      
        LinkedListScratch  list=new LinkedListScratch ();
        list.addLast("is ");
        list.addFirst("This ");
        list.printList();
        //System.out.println(list);
    }
}

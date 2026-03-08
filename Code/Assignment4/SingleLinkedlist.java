package Assignment4;

public class SingleLinkedlist {
    Node head;
    class Node{
        protected int reg_no;
        protected float marks;
        protected Node next;

        Node(int reg_no,float marks)
        {
            this.reg_no=reg_no;
            this.marks=marks;
        }
    }

    public void InsBeg(int reg_no,float marks)
    {
        System.out.println("Adding in beginning....");
        Node newNode=new Node( reg_no,  marks);
        if(head==null)
        {
            head=newNode;
            return;
        }
        newNode.next=head;
        head=newNode;
    }
    

    public void sort()
    {
        System.out.println("Sorting....");
        if(head == null || head.next ==null)
        {
            return;
        }
        // Node currNode= head;
        // Node temp=currNode.next;
        int c=0;
    
        Node currNode1=head;
        while(currNode1 !=null)
        {
            currNode1=currNode1.next;
            c++;
        }

        for(int i=0;i<c;i++)
        {
            for(int j=0;j<c-i-1;j++)
            {        
        Node currNode= head;
        Node temp=currNode.next;
                if (currNode.marks>temp.marks) {
                    float t=currNode.marks;
                    currNode.marks=temp.marks;
                    temp.marks=t;
                }
                currNode=temp;
                temp=temp.next;
            }
        }
        
    }
    
    public void InsEnd(int reg_no,float marks)
    {
        System.out.println("Adding in end ....");
         Node newNode=new Node(reg_no,  marks);
         if(head == null)
         {
            head= newNode;
         }
         Node currNode =head;
         while(currNode.next !=null)
         {
            currNode=currNode.next;
         }
         currNode.next=newNode;
        // newNode=null;
    }

    
    public  void length(){
        System.out.println("total node count....");
      // Node curNode=new Node(data);
        int len=0;
        Node currNode = head;
        while(currNode != null)
        {
            len++;
            currNode=currNode.next;
        }
        System.out.println(len);
    }
    public  void InsAnypos(int reg_no,float marks)
    {
        System.out.println("Insert at any position....");
        Node newNode=new Node(reg_no,  marks);
        int pos=3;
         if(head == null)
         {
            head= newNode;
         }
         Node currNode =head;
         for(int i=1;i<pos-1 && currNode != null;i++)
         {
            currNode=currNode.next;

            if(currNode == null)
            {
                System.out.println("position out of range.");
            }
            newNode.next=currNode.next;
            currNode.next=newNode;

         }
    }
    public void DelBeg()
    {
        System.out.println("Deleting from beginning....");
        //Node newNode=new Node(reg_no,  marks);
        if(head == null)
        {
            System.out.println("List is empty.");
        }
        head=head.next;
    }

    public void delEnd()
    {
        System.out.println("Deleting from end....");
        if(head == null)
        {
            System.out.println("List is empty.");
        }
        if(head.next == null)
        {
            System.out.println();
        }
        Node currNode=head;
        Node lastNode=head.next;
        while(lastNode.next != null)
        {
            currNode=currNode.next;
            lastNode=lastNode.next;


        }
        currNode.next=null; 
    }
    public void DelAny()
    {
       System.out.println("Deleting from any position....");
        int pos=2;

        if(pos <1)
        {
            System.out.println("value does not exist :");
        }
        Node temp=head;
        for(int i=1;i<pos-1;i++)
        {
            temp=temp.next;
        }
        temp.next=temp.next.next;

        
    }
    public void search (int reg_no,  float marks)
    {
        System.out.println("Searching....");
        //Node neNode=new Node(reg_no, marks);

        int target=15;
        float newMarks=12;
        Node currNode=head;
        int c=0;
        while(currNode !=null)
        {
            if(currNode.reg_no == target)
            {
                currNode.marks=newMarks;
                c=c+1;
                return;
            }
            currNode=currNode.next;
        }
        if(c==0)
        {
            System.out.println("Node not present");
        }
       
    }

    public void printList()
    {
    System.out.println("Printing....");
        Node currNode=head;
        while(currNode!=null)
        {
            System.out.println(currNode.reg_no + " " + currNode.marks);
            currNode=currNode.next;
        }
    }
    public static void main(String[] args) {
        SingleLinkedlist l=new SingleLinkedlist();
        
        l.InsBeg(15,34.2f);
        l.InsBeg(18,34.2f);
        l.InsBeg(11,34.2f);
        l.printList();
        System.out.println();
       // int len=0;
        l.length();
        l.InsEnd(14,34.5f);
        l.printList();
        System.out.println();
        l.InsAnypos(3, 12.3f);
        l.printList();
        System.out.println();
        l.DelBeg();
        l.printList();

        System.out.println();
        l.delEnd();
        l.printList();

        System.out.println();
        l.DelAny();
        l.printList();

        System.out.println();
        l.sort();
        l.InsBeg(12,33.8f);

        l.printList();

        l.search(15, 19);
        l.printList();
    }
}

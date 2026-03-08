import java.util.*;
public class LinkedList1 {
    public static void main(String[] args) {
       LinkedList<String> list=new LinkedList<String>(); 

       list.add("is");
       list.add("a");
       list.add("list");
       list.addFirst("This");
       list.add(3,"Linked");

       System.out.println(list);

       list.remove(3);
       list.removeFirst();
       list.removeLast();

       System.out.println(list);
    }
}

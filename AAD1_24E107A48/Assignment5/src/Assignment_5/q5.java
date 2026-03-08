package Assignment_5;
import java.util.Scanner;
class Node{
	int data;
	Node next;
}
class singlyLinkedList{
	Node start;
	void insert(int value) {
		Node newNode=new Node();
		newNode.data=value;
		if(start==null){	
			start=newNode;
			return;
		}
		Node temp=start;
		while(temp.next!=null)
			temp=temp.next;
		temp.next=newNode;
	
public class q5 {
 
	public static void main(String[] args) {
	 
	}

}


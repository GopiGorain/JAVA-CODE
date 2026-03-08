import java.util.*;
public class removeAnyElement 
{
    public static void main(String[] args) 
    {
       Scanner sc =new Scanner(System.in);
       int size=sc.nextInt();
       int[] arr=new int[size];

       for(int i=0;i<arr.length;i++)
       {
        arr[i]=sc.nextInt();
       }
       System.out.println("enter element you want to remove");
       int r=sc.nextInt();


       System.out.println("Element after removed");
       for(int i=0;i<arr.length;i++)
       {
        if(arr[i] != r)
        {
            System.out.println(arr[i]);
        }
       }
    }
}

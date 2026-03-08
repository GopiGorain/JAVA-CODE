import java.util.*;
public class searchElement
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr =new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("array");
        for(int i=0;i<n;i++)
        {
            System.out.println(arr[i]);
        }
        System.out.println("Enter the element you want to find-");
        int same=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            if(same==arr[i])
            System.out.println("present number-"+same);
            else
            {
                System.out.println("-1");
            }
        }
    }
}

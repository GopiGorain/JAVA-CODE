
import java.util.*;
public class linearSearch 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        
        int size=sc.nextInt();
        
        int arr[]=new int[size];
        for(int i=0;i<size;i++)
        {
             arr[i]=sc.nextInt();
        }
        System.out.println("Enter the number you want search");
        int x=sc.nextInt();

        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==x)
            {
                int index=i;
                System.out.println("your index is ");
                System.out.println(index);
                break;
            }
        }
    }
    
}

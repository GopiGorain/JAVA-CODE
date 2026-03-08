import java.util.*;
public class evenArray 
{
    public static void main(String[] args) 
    {
        System.out.println("enter how many numbers you want-");
        Scanner sc =new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr=new int[size];

        for(int i=0;i<size;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("Even array are-");
        for(int i=0;i<size;i++)
        {
            if(arr[i]%2==0)
            {
                System.out.println(arr[i]);
            }
        }
        
    }
}

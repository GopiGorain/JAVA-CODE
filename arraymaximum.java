import java.util.*;
public class arraymaximum 
{
    public static void main(String[] args)
    {
        int max;
        System.out.println("Enter the number of of array you want-");
        Scanner sc =new Scanner(System.in);
        int size=sc.nextInt();
        int[] number=new int[size];
        for(int i=0;i<size;i++)
        {
            number[i]=sc.nextInt();
        }
        max=number[0];
        for(int i=0;i<size;i++)
        {
            
            if(max<number[i])
            {
            
                max=number[i];
            }
        }
        System.out.println("maximum number is-:"+max);
    }
}
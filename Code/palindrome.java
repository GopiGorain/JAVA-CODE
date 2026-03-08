import java.util.*;
public class palindrome 
{
     public static void palin(int num)
    {
        int temp;
        int rem=0;int rev=0;
        temp=num;
        while(num>0)
        {
            rem=num%10;
            rev=(rev*10)+rem;
            num=num/10;
        }
           
        if (temp==rev)
          
        System.out.println("palindrome numer");
        else
            System.out.println("non palindrome");
    }    
    public static void main(String args[])
    {
          Scanner sc =new Scanner(System.in);
          int num = sc.nextInt();
        
     
        palin(num);
        
    }
    
}

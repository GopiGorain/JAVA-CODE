import java.util.*;
public class neonnumber 
{
    public static void neon(int num)
    {
       int temp=num;
        int r,sum=0;
        num=num*num;
        while(num>0)
        {
        r=num%10;
        sum=sum+r;
        num=num/10;
        }

        if(sum==temp)
        System.out.println("neon number");
        else
        System.out.println("non neon number");
    }
    public static void main(String[] args) 
    {
        Scanner sc =new Scanner(System.in);
        int num=sc.nextInt();

        neon(num);

        sc.close();
    }
}

import java.util.*;
public class XpowerN 
{
    int x;int n;
    public static void powerXN(double num)
    {
        // for(int i=1;i<n;i++)
        // num=math.pow(x,n);
        System.out.println(num);
    }
    public static void main(String args[])
    {
        int num=1;
    Scanner sc=new Scanner(System.in);
    System.out.println("enter value of x");
    int x=sc.nextInt();
    System.out.println("enter value of n");
    int n=sc.nextInt();
    for(int i=1;i<=n;i++)
       num=x*num;

    powerXN(num);
    }
}

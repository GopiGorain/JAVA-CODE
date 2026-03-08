import java.util.*;
public class fibonacci
{
    public static void fibonacciS(int sum)
    {
        int a=0;
        int b=1;
        sum=a+b;
        sum=b;
        b=a;
        System.out.println(a);
        System.out.println(b);
        System.out.println(sum);
    }
    public static void main(String[] args) 
    {
    int sum=0;
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    
    fibonacciS(sum);
    sc.close();
    }
}
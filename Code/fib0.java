import java.util.*;
public class fib0 
{
    public static void fibo(int n)
    {
        int i=2;int sum=0;
        int a=0;
        int b=1;
        while(i<n)
        {
            // int a=0;
            // int b=1;
            sum=a+b;
            a=b;
            b=sum;
            i++;
        }
        System.out.println(sum);
    }
    public static void main(String[] args) 
    {
        
        Scanner sc =new  Scanner(System.in);
        int n=sc.nextInt();

        fibo(n);
    }
    
    
}

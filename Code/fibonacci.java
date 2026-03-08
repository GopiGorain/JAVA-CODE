import java.util.*;
public class fibonacci
{
    public static void fibonacciS(int n)
    {
        int sum=0;
        int a=0;
        System.out.print(a+" ");
        int b=1;
        System.out.print(b+" "); 
       for (int i = 2; i <=n; i++) {
        sum=a+b;
        System.out.print(sum +" ");
        a=b;
        b=sum;
        //b=sum;
       }  
        
    }
    public static void main(String[] args) 
    {
    
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    fibonacciS(n);
    //System.out.println();
    }
}
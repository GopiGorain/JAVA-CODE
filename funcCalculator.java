import java.util.*;
public class funcCalculator
{
    public static void printSum(int sum)
    {
       System.out.println(sum);
        return;
    }
    public static void printSub(int sub)
    {
       System.out.println(sub);
        return;
    }
    public static void printMul(int mul)
    {
       System.out.println(mul);
        return;
    }
    public static void printDiv(int div)
    {
       System.out.println(div);
        return;
    }
    public static void main(String[] args) 
    {
        System.out.println("Enter your choice:- 1:sum,2:sub,3:mul,4:div");
        Scanner sc = new Scanner(System.in);
        int c=sc.nextInt();
        System.out.println("Enter 1st no-");
        int a=sc.nextInt();
        System.out.println("Enter 2nd no-");
        int b=sc.nextInt();
        int sum =a + b;
        int sub=a-b;
        int mul=a*b;
        int div=a/b;


        if(c==1)
        printSum(sum);
        if(c==2)
        printSub(sub);
        if(c==3)
        printMul(mul);
        if(c==4)
        printDiv(div);
        
    }
}


 import java.util.*;
public class funcSub
{
    public static void printSub(int num1, int num2)
    {
       System.out.println(num1-num2);
    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();

        printSub(a, b);
        sc.close();
    }
}

    


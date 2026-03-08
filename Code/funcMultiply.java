
import java.util.*;
public class funcMultiply
{
    public static void printMul(int mul)
    {
       System.out.println(mul);
        return;
    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int mul =a * b;

        printMul(mul);
    }
}


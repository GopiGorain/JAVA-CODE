import java.util.*;
public class funcDivide
{
    public static void printdivide(int div)
    {
       System.out.println(div);
        return;
    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int div =a / b;

        printdivide(div);
    }
}



import java.util.*;
public class greaterof2no 
{
    public static void greater(int num1 ,int num2)
    {
        if(num1>num2)
        {
        System.out.println("1st no is greater");
        } 
        else
        {
            System.out.println("2nd no is greater");
        }
    }
    public static void main(String[] args) 
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("1st num enter");
        int num1=sc.nextInt();
        System.out.println("2nd num enter");
        int num2=sc.nextInt();

        greater(num1,num2);

    }

}

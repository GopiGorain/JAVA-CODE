import java.util.*;
public class average
{
    public static void averageNum(int avg)
    {
        System.out.println(avg);
        return;
    }
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the 1st no");
        int a=sc.nextInt();
        System.out.println("Enter the 2nd no");
        int b=sc.nextInt();
        System.out.println("Enter the 3rd no");
        int c=sc.nextInt();
        System.out.println("Average number is- ");
        int avg=(a+b+c)/3;

        averageNum(avg);
    }
}
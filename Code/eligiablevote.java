import java.util.*;
public class eligiablevote 
{
    public static void eligiableVote(int age)
    {
        if(age>=18)
        {
            System.out.println("eligiable");
        }
        else
        {
            System.out.println("none eligiable");
        }
    }
    public static void main(String args[])
    {
        System.out.println("Enter the age:-");
    Scanner sc =new Scanner(System.in);
    int age=sc.nextInt();

    eligiableVote(age);
    }
}

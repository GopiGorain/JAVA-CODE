import java.util.*;
public class passwordChecker {
    public static boolean password(String str)
    {
        if(str.length()<8)
        {
            return false;
        }
        int digit_count=0;
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)>='A' && str.charAt(i)<='Z' || str.charAt(i)>='a' && str.charAt(i)<='z' ||str.charAt(i)>='0' && str.charAt(i)<='9')
            {
                if(str.charAt(i)>='0' && str.charAt(i)<='9' )
                {
                    digit_count++;
                }
            }
           
        }
        if(digit_count>=2)
        {
            return true;
        }else{
        return false;
        }
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the password: ");
        String str=sc.next();
        if(password(str))
        {
            System.out.println("valid pasword :");
        }else{
            System.out.println("Invalid password");
        }
    }
}

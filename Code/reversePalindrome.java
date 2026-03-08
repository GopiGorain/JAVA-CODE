import java.util.*;
public class reversePalindrome {
    public static int reverse(int number)
    {
        int sum=0;
        while(number!=0)
        {
            int n=number%10;
            sum=sum*10+n;
            number/=10;
        }
        System.out.println(sum);
        return sum;
    }
    public static boolean ispalindrome(int number)
    {
        // System.out.println(number);
        // int num=reverse(number);
        // return number==num;
        return number==reverse(number);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int number=sc.nextInt();
        if(ispalindrome(number))
        {
            System.out.println(number+" is a palindrome");
        }else{
            System.out.println(number+" is not a palindrome");
        }
        //System.out.println(ispalindrome(number));
    }
}

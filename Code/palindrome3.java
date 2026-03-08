import java.util.*;
public class palindrome3 {
    
    public static int reverse(int number)
    {
        int rev=0;
        while(number !=0)
        {
            int p=number%10;
            rev=rev*10+p;
            number/=10;
        }
        return rev;
    }
    public static boolean ispalindrome(int number)
    {
        return number==reverse(number);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int number=sc.nextInt();
        reverse(number);
        // if(ispalindrome(number)){
        //     System.out.println(number+" Number is a palindrome :");
        // }else{
        //     System.out.println(number+" Number is not a  palindrome :");
        // }
        System.out.println(number + " " +(ispalindrome(number)?"is palindrome " :"is not palindrome"));

    }
}
